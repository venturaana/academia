package com.classes.VIEW;
import com.classes.Conexao.Conexao;
import com.classes.MODEL.BO.UnidadeBO;
import com.classes.MODEL.DAO.MySQL.ConsultaDAO;
import com.classes.MODEL.DTO.*;
import java.io.IOException;
import java.nio.file.Path;
import java.sql.*;
import java.util.*;
public class MainAcademia {
    private final Entrada entrada;
    private final Formularios forms;
    private MainAcademia(Entrada entrada) {
        this.entrada = entrada;
        this.forms = new Formularios(entrada);
    }
    private int inteiro(String campo) { return entrada.lerInteger(campo,true); }
    private java.sql.Date data(String campo) { return entrada.lerDate(campo,true); }
    public static void main(String[] args) {
        if (args.length == 1 && "--console".equals(args[0])) {
            iniciar(new Entrada());
        } else {
            iniciar(new EntradaGrafica());
        }
    }
    private static void iniciar(Entrada entrada) {
        try (Connection conexao = Conexao.conectar()) {
            new MainAcademia(entrada).executar(conexao);
        } catch (Entrada.Cancelada e) {
            // O usuário fechou a tela de login.
        } catch (SQLException | IllegalArgumentException e) {
            entrada.erro(e.getMessage());
        }
    }
    private void executar(Connection conexao) throws SQLException {
        ConsultaDAO consultas = new ConsultaDAO(conexao);
        String cpf = entrada.lerString("CPF de login", true).replace(".", "").replace("-", "");
        int pessoa = ((Number) consultas.valor("SELECT ID_PESSOA FROM PESSOA WHERE CPF_LOGIN=?", cpf)).intValue();
        conexao.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
        while (true) {
            var unidades = consultas.pesquisar("""
                    SELECT a.ID_ACADEMIA, a.NOME, v.PERFIL
                    FROM VW_PERFIL_EFETIVO v JOIN ACADEMIA a USING(ID_ACADEMIA)
                    WHERE v.ID_PESSOA=? ORDER BY a.NOME
                    """, pessoa);
            Integer unidade = entrada.escolherUnidade(unidades);
            if (unidade == null || unidade == 0) return;
            UnidadeBO bo = new UnidadeBO(conexao, unidade, pessoa);
            while (true) {
                Integer opcao = entrada.escolherOperacao(bo.perfil());
                if (opcao == null) break;
                if (opcao == 5 || opcao == 27) {
                    try {
                        if (opcao == 5) {
                            gerarIndividual(conexao, bo, pessoa, unidade);
                        } else {
                            gerarGraficos(conexao, bo, unidade);
                        }
                    } catch (Entrada.Cancelada e) {
                        // Consulta cancelada.
                    } catch (SQLException | IOException | IllegalArgumentException | SecurityException e) {
                        entrada.erro(e.getMessage());
                    }
                    continue;
                }
                conexao.setAutoCommit(false);
                try {
                    operar(opcao, bo, conexao, consultas, pessoa, unidade);
                    conexao.commit();
                    entrada.mostrar("Operação concluída.");
                } catch (Entrada.Cancelada e) {
                    conexao.rollback();
                } catch (SQLException | RuntimeException e) {
                    conexao.rollback();
                    entrada.erro(e.getMessage());
                } finally {
                    conexao.setAutoCommit(true);
                }
                if (!(entrada instanceof EntradaGrafica)) break;
            }
        }
    }
    private void gerarIndividual(Connection conexao, UnidadeBO bo, int pessoa, int unidade)
            throws SQLException, IOException {
        String perfil = bo.perfil();
        if ("ALUNO".equals(perfil)) {
            RelatoriosAcademia.gerarRelatorioIndividual(conexao, pessoa, unidade);
        } else if ("GESTOR".equals(perfil) || "COLABORADOR".equals(perfil)) {
            int aluno = inteiro("ID da pessoa avaliada");
            RelatoriosAcademia.gerarRelatorioIndividual(conexao, pessoa, unidade, aluno);
        } else {
            // Preserva a consulta anterior ao próprio histórico, sujeita à regra do BO.
            mostrar(bo.historico(pessoa));
        }
    }

    private void gerarGraficos(Connection conexao, UnidadeBO bo, int unidade) throws SQLException, IOException {
        if (!"GESTOR".equals(bo.perfil())) {
            throw new IllegalArgumentException("A geração de gráficos é reservada ao gestor da unidade.");
        }
        Path arquivo = RelatoriosAcademia.gerarArquivo(conexao, unidade);
        try {
            RelatoriosAcademia.abrir(arquivo);
        } catch (IOException e) {
            entrada.erro("Abra o relatório manualmente no navegador.");
        }
        entrada.mostrar("Relatório gerado em:\n" + arquivo);
    }
    private void operar(int opcao, UnidadeBO bo, Connection conexao, ConsultaDAO consultas,int pessoa,int unidade) throws SQLException {
        switch(opcao) {
        case 1:
            mostrar(consultas.pesquisar("SELECT p.*,e.* FROM PESSOA p LEFT JOIN ENDERECO e USING(ID_PESSOA) WHERE p.ID_PESSOA=?",pessoa)); break;
        case 2: mostrar(bo.aulas()); break;
        case 3: bo.checkIn(forms.lerCheckIn("ID_ACADEMIA")); break;
        case 4: bo.cancelarCheckIn(inteiro("Aula"),inteiro("Pessoa do check-in")); break;
        
        case 6: cadastrarPessoa(bo, conexao, consultas); break;
        case 7: bo.vincular(inteiro("ID da pessoa existente")); break;
        case 8: bo.cadastrarPlano(forms.lerPlano("ID_ACADEMIA")); break;
        case 9: bo.cadastrarAula(forms.lerAula("ID_ACADEMIA")); break;
        case 10:
            Avaliacao ficha=forms.lerAvaliacao("ID_ACADEMIA","ID_RESPONSAVEL_CADASTRO");
            List<OcorrenciaSaude> ocorrencias=new ArrayList<>();
            int quantidade=inteiro("Número de ocorrências de saúde");
            for(int i=0;i<quantidade;i++) ocorrencias.add(forms.lerOcorrenciaSaude("ID_AVALIACAO"));
            bo.avaliar(ficha,ocorrencias); break;
        case 11:
            Contrato contrato=forms.lerContrato("ID_ACADEMIA");
            PeriodoContrato inicial=forms.lerPeriodoContrato("ID_CONTRATO","NUMERO_PERIODO","DURACAO_MESES","ATIVO");
            bo.vender(contrato,inicial,parcelas()); break;
        case 12:
            PeriodoContrato proximo=forms.lerPeriodoContrato("NUMERO_PERIODO","DATA_INICIO","DURACAO_MESES","ATIVO");
            bo.renovar(proximo,parcelas()); break;
        case 13: bo.pagar(forms.lerPagamento()); break;
        case 14: bo.autorizar(forms.lerAutorizacaoRecorrencia("DATA_CANCELAMENTO")); break;
        case 15: bo.cancelarAutorizacao(inteiro("Autorização")); break;
        case 16: bo.cadastrarBeneficiario(forms.lerBeneficiario()); break;
        case 17: bo.despesa(forms.lerDespesa("ID_ACADEMIA")); break;
        case 18: bo.baixar(forms.lerBaixaDespesa("ID_ACADEMIA","ID_GESTOR")); break;
        case 19: mostrar(bo.financeiro(inteiro("1 Entradas realizadas | 2 Saídas realizadas | 3 Contas a pagar"),data("De"),data("Até"))); break;
        case 20: bo.iniciarAtuacao(forms.lerAtuacao("ID_ACADEMIA","DATA_FIM")); break;
        case 21: bo.encerrarColaborador(inteiro("Atuação"),data("Último dia de atuação")); break;
        case 22:
            int titular=inteiro("Pessoa titular");
            if(titular!=pessoa && !Arrays.asList("GESTOR","COLABORADOR").contains(bo.perfil())) throw new IllegalArgumentException("Consulta restrita ao titular.");
            mostrar(consultas.pesquisar("SELECT c.ID_PLANO,p.DATA_INICIO,p.DATA_FIM,b.* FROM CONTRATO c JOIN PERIODO_CONTRATO p USING(ID_CONTRATO) JOIN VW_COBRANCA b USING(ID_CONTRATO,ID_PERIODO) WHERE c.ID_ACADEMIA=? AND c.ID_PESSOA=? ORDER BY c.ID_CONTRATO,p.NUMERO_PERIODO,b.NUMERO_PARCELA",unidade,titular)); break;
        case 23: bo.associarRecorrencia(inteiro("Cobrança"),inteiro("Autorização")); break;
        case 24: bo.atualizarProfissao(entrada.lerString("Profissão",false)); break;
        case 25: mostrar(bo.planos()); break;
        case 26: bo.renovarComRecorrencia(inteiro("Contrato"),inteiro("Autorização"),inteiro("ID do novo período"),inteiro("Primeiro ID livre da sequência de cobranças"),data("Primeiro vencimento"),inteiro("Parcelas no período")); break;
        default: throw new IllegalArgumentException("Opção inválida.");
        }
    }
    private void cadastrarPessoa(UnidadeBO bo, Connection conexao, ConsultaDAO consultas) throws SQLException {
        Pessoa nova = forms.lerPessoa("ID_PESSOA");
        List<Endereco> enderecos = entrada.lerEnderecos(forms);
        nova.setEnderecos(enderecos.toArray(Endereco[]::new));
        corrigirCpfDuplicado(consultas, nova);
        while (true) {
            try {
                bo.cadastrarPessoa(nova);
                return;
            } catch (SQLException erro) {
                if (erro.getErrorCode() != 1062) throw erro;
                conexao.rollback();
                if (!corrigirCpfDuplicado(consultas, nova)) throw erro;
            }
        }
    }
    private boolean corrigirCpfDuplicado(ConsultaDAO consultas, Pessoa pessoa)
            throws SQLException {
        boolean corrigiu = false;
        String cpfConsulta = "SELECT 1 FROM PESSOA WHERE CPF_LOGIN=?";
        while (!consultas.pesquisar(cpfConsulta, pessoa.getCpf().replace(".", "").replace("-", "")).isEmpty()) {
            entrada.erro("O CPF já está cadastrado. Corrija o CPF ou use a opção de vincular pessoa existente.");
            pessoa.setCpf(forms.lerCpf());
            corrigiu = true;
        }
        return corrigiu;
    }
    private List<Cobranca> parcelas() {
        List<Cobranca> lista=new ArrayList<>();
        int quantidade=inteiro("Quantidade de parcelas deste período");
        for(int i=0;i<quantidade;i++) lista.add(forms.lerCobranca("ID_CONTRATO","ID_PERIODO","NUMERO_PARCELA"));
        return lista;
    }
    private void mostrar(List<Map<String,Object>> lista) {
        if (lista.isEmpty()) {
            entrada.mostrar("Nenhum registro encontrado.");
            return;
        }
        entrada.mostrar(String.join("\n", lista.stream().map(Map::toString).toList()));
    }
}
