package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class UnidadeBO {
    private final Connection conexao;
    private final ConsultaDAO dao;
    private final int unidade, operador;

    public UnidadeBO(Connection conexao, int unidade, int operador) {
        this.conexao = conexao;
        this.dao = new ConsultaDAO(conexao);
        this.unidade = unidade;
        this.operador = operador;
    }
    public String perfil() throws SQLException {
        return dao.valor("SELECT PERFIL FROM VW_PERFIL_EFETIVO WHERE ID_ACADEMIA=? AND ID_PESSOA=?",unidade,operador).toString();
    }
    private void exigir(String... permitidos) throws SQLException {
        bloquearUnidade();
        if (!Arrays.asList(permitidos).contains(perfil())) throw new IllegalArgumentException("Perfil sem permissão nesta unidade.");
    }
    private void equipe() throws SQLException { exigir("GESTOR","COLABORADOR"); }
    public void bloquearUnidade() throws SQLException {
        dao.valor("SELECT ID_ACADEMIA FROM ACADEMIA WHERE ID_ACADEMIA=? FOR UPDATE", unidade);
    }
    public void cadastrarPessoa(Pessoa pessoa) throws SQLException {
        equipe();
        new PessoaDAO().inserir(conexao,pessoa);
        vincular(pessoa.getIdPessoa());
        for (Endereco endereco : pessoa.getEnderecos()) {
            endereco.setIdPessoa(pessoa.getIdPessoa());
            new EnderecoDAO().inserir(conexao,endereco);
        }
    }
    public void vincular(int pessoa) throws SQLException {
        equipe();
        Vinculo vinculo = new Vinculo();
        vinculo.setIdPessoa(pessoa);
        vinculo.setIdAcademia(unidade);
        new VinculoDAO().inserir(conexao,vinculo);
    }
    public void cadastrarPlano(Plano plano) throws SQLException {
        exigir("GESTOR");
        plano.setIdAcademia(unidade);
        new PlanoDAO().inserir(conexao,plano);
    }
    public void cadastrarAula(Aula aula) throws SQLException {
        equipe();
        aula.setIdAcademia(unidade);
        new AulaDAO().inserir(conexao,aula);
    }
    public void avaliar(Avaliacao ficha, List<OcorrenciaSaude> ocorrencias) throws SQLException {
        equipe();
        ficha.setIdAcademia(unidade);
        ficha.setIdResponsavelCadastro(operador);
        new AvaliacaoDAO().inserir(conexao,ficha);
        for (OcorrenciaSaude item : ocorrencias) {
            item.setIdAvaliacao(ficha.getIdAvaliacao());
            new OcorrenciaSaudeDAO().inserir(conexao,item);
        }
    }
    public List<Map<String,Object>> historico(int pessoa) throws SQLException {
        if (pessoa != operador) equipe();
        else exigir("ALUNO","GESTOR","COLABORADOR");
        return dao.pesquisar("SELECT a.*, o.ORIGEM, o.DESCRICAO FROM VW_HISTORICO_AVALIACOES a LEFT JOIN OCORRENCIA_SAUDE o USING(ID_AVALIACAO) WHERE a.ID_ACADEMIA=? AND a.ID_PESSOA=? ORDER BY DATA_AVALIACAO DESC",unidade,pessoa);
    }
    public void checkIn(CheckIn registro) throws SQLException {
        if (registro.getIdPessoa()!=operador) equipe();
        else exigir("GESTOR","COLABORADOR","ALUNO");
        registro.setIdAcademia(unidade);
        new CheckInDAO().inserir(conexao,registro);
    }
    public void cancelarCheckIn(int aula,int pessoa) throws SQLException {
        if (pessoa!=operador) equipe();
        dao.alterar("UPDATE CHECK_IN SET CANCELADO_EM=CURRENT_TIMESTAMP WHERE ID_AULA=? AND ID_ACADEMIA=? AND ID_PESSOA=? AND CANCELADO_EM IS NULL",aula,unidade,pessoa);
    }
    public void vender(Contrato contrato, PeriodoContrato periodo, List<Cobranca> parcelas) throws SQLException {
        equipe();
        contrato.setIdAcademia(unidade);
        new ContratoDAO().inserir(conexao,contrato);
        periodo.setIdContrato(contrato.getIdContrato());
        periodo.setNumeroPeriodo(1);
        if (periodo.getDataInicio().before(contrato.getDataContratacao())) throw new IllegalArgumentException("Início anterior à contratação.");
        gravarPeriodo(periodo,parcelas);
    }
    public void renovar(PeriodoContrato periodo,List<Cobranca> parcelas) throws SQLException {
        equipe();
        validarContrato(periodo.getIdContrato());
        Map<String,Object> ultimo = dao.pesquisar("SELECT NUMERO_PERIODO, DATA_FIM FROM PERIODO_CONTRATO WHERE ID_CONTRATO=? ORDER BY NUMERO_PERIODO DESC LIMIT 1",periodo.getIdContrato()).get(0);
        periodo.setNumeroPeriodo(((Number)ultimo.get("NUMERO_PERIODO")).intValue()+1);
        periodo.setDataInicio(Date.valueOf(((Date)ultimo.get("DATA_FIM")).toLocalDate().plusDays(1)));
        gravarPeriodo(periodo,parcelas);
    }
    private void validarContrato(int contrato) throws SQLException {
        dao.valor("SELECT ID_CONTRATO FROM CONTRATO WHERE ID_CONTRATO=? AND ID_ACADEMIA=?",contrato,unidade);
    }
    private void gravarPeriodo(PeriodoContrato periodo,List<Cobranca> parcelas) throws SQLException {
        int contrato = periodo.getIdContrato();
        Number meses = (Number)dao.valor("SELECT p.DURACAO_MESES FROM CONTRATO c JOIN PLANO p ON p.ID_PLANO=c.ID_PLANO AND p.ID_ACADEMIA=c.ID_ACADEMIA WHERE c.ID_CONTRATO=? AND c.ID_ACADEMIA=?",contrato,unidade);
        periodo.setDuracaoMeses(meses.intValue());
        periodo.setAtivo(true);
        BigDecimal total = BigDecimal.ZERO;
        for (Cobranca parcela : parcelas) total = total.add(parcela.getValor().setScale(2,java.math.RoundingMode.UNNECESSARY));
        if (parcelas.isEmpty() || total.compareTo(periodo.getValorAcordado())!=0)
            throw new IllegalArgumentException("A soma das parcelas deve corresponder ao valor do período.");
        new PeriodoContratoDAO().inserir(conexao,periodo);
        int numero = 0;
        for (Cobranca parcela : parcelas) {
            parcela.setIdContrato(contrato);
            parcela.setIdPeriodo(periodo.getIdPeriodo());
            parcela.setNumeroParcela(++numero);
            if (parcela.getIdAutorizacao()!=null) validarRecorrencia(parcela);
            new CobrancaDAO().inserir(conexao,parcela);
        }
    }
    private void validarRecorrencia(Cobranca parcela) throws SQLException {
        Map<String,Object> a = dao.pesquisar("SELECT * FROM AUTORIZACAO_RECORRENCIA WHERE ID_AUTORIZACAO=? AND ID_CONTRATO=?",parcela.getIdAutorizacao(),parcela.getIdContrato()).stream().findFirst().orElseThrow(()->new IllegalArgumentException("Autorização incompatível com contrato."));
        java.time.LocalDate inicio=((Date)a.get("DATA_INICIO")).toLocalDate();
        java.time.LocalDate data=parcela.getVencimento().toLocalDate();
        boolean corresponde;
        if (a.get("PERIODICIDADE_DIAS")!=null) {
            long dias=java.time.temporal.ChronoUnit.DAYS.between(inicio,data);
            corresponde=dias % ((Number)a.get("PERIODICIDADE_DIAS")).longValue()==0;
        } else {
            long meses=java.time.temporal.ChronoUnit.MONTHS.between(java.time.YearMonth.from(inicio),java.time.YearMonth.from(data));
            corresponde=meses % ((Number)a.get("PERIODICIDADE_MESES")).longValue()==0 && inicio.plusMonths(meses).equals(data);
        }
        if (!corresponde || data.isBefore(inicio) || a.get("DATA_CANCELAMENTO")!=null ||
            (a.get("DATA_FIM")!=null && parcela.getVencimento().after((Date)a.get("DATA_FIM"))) ||
            parcela.getValor().compareTo((BigDecimal)a.get("VALOR"))!=0)
            throw new IllegalArgumentException("Valor, vigência ou periodicidade incompatível com a autorização.");
    }
    public void autorizar(AutorizacaoRecorrencia a) throws SQLException {
        equipe(); validarContrato(a.getIdContrato()); new AutorizacaoRecorrenciaDAO().inserir(conexao,a);
    }
    public void renovarComRecorrencia(int contrato, int autorizacao, int idPeriodo, int primeiroId, Date vencimento, int quantidade) throws SQLException {
        equipe();
        validarContrato(contrato);
        if (quantidade < 1) throw new IllegalArgumentException("Informe pelo menos uma cobrança.");
        Map<String,Object> regra=dao.pesquisar("SELECT * FROM AUTORIZACAO_RECORRENCIA WHERE ID_CONTRATO=? AND ID_AUTORIZACAO=?",contrato,autorizacao)
                .stream().findFirst().orElseThrow(()->new IllegalArgumentException("Autorização inexistente no contrato."));
        BigDecimal valor=(BigDecimal)regra.get("VALOR");
        java.time.LocalDate primeiro=vencimento.toLocalDate();
        java.time.LocalDate origem=((Date)regra.get("DATA_INICIO")).toLocalDate();
        List<Cobranca> parcelas=new ArrayList<>();
        for(int i=0;i<quantidade;i++) {
            java.time.LocalDate data;
            if(regra.get("PERIODICIDADE_DIAS")!=null)
                data=primeiro.plusDays((long)i*((Number)regra.get("PERIODICIDADE_DIAS")).intValue());
            else {
                long meses=java.time.temporal.ChronoUnit.MONTHS.between(java.time.YearMonth.from(origem),java.time.YearMonth.from(primeiro));
                data=origem.plusMonths(meses+(long)i*((Number)regra.get("PERIODICIDADE_MESES")).intValue());
                if(i==0 && !data.equals(primeiro)) throw new IllegalArgumentException("Primeiro vencimento fora do calendário autorizado.");
            }
            Number emitidas=(Number)dao.valor("SELECT COUNT(*) FROM COBRANCA WHERE ID_AUTORIZACAO=? AND VENCIMENTO=?",autorizacao,Date.valueOf(data));
            if(emitidas.intValue()>0) throw new IllegalArgumentException("Cobrança recorrente já emitida para a data.");
            Cobranca item=new Cobranca();
            item.setIdCobranca(Math.addExact(primeiroId,i)); item.setIdAutorizacao(autorizacao);
            item.setValor(valor); item.setVencimento(Date.valueOf(data)); parcelas.add(item);
        }
        PeriodoContrato periodo=new PeriodoContrato();
        periodo.setIdPeriodo(idPeriodo); periodo.setIdContrato(contrato);
        periodo.setValorAcordado(valor.multiply(BigDecimal.valueOf(quantidade)));
        renovar(periodo,parcelas);
    }
    public void cancelarAutorizacao(int id) throws SQLException {
        equipe();
        dao.alterar("UPDATE AUTORIZACAO_RECORRENCIA a JOIN CONTRATO c USING(ID_CONTRATO) SET a.DATA_CANCELAMENTO=CURRENT_DATE WHERE a.ID_AUTORIZACAO=? AND c.ID_ACADEMIA=? AND a.DATA_CANCELAMENTO IS NULL",id,unidade);
    }
    public void associarRecorrencia(int cobranca, int autorizacao) throws SQLException {
        equipe();
        Map<String,Object> dados = dao.pesquisar(
            "SELECT b.* FROM VW_COBRANCA b JOIN CONTRATO c USING(ID_CONTRATO) WHERE b.ID_COBRANCA=? AND c.ID_ACADEMIA=? AND b.DATA_PAGAMENTO IS NULL AND b.ID_AUTORIZACAO IS NULL",
            cobranca,unidade).stream().findFirst().orElseThrow(()->new IllegalArgumentException("Cobrança indisponível."));
        Cobranca parcela=new Cobranca();
        parcela.setIdAutorizacao(autorizacao);
        parcela.setIdContrato(((Number)dados.get("ID_CONTRATO")).intValue());
        parcela.setValor((BigDecimal)dados.get("VALOR"));
        parcela.setVencimento((Date)dados.get("VENCIMENTO"));
        validarRecorrencia(parcela);
        dao.alterar("UPDATE COBRANCA SET ID_AUTORIZACAO=? WHERE ID_COBRANCA=? AND ID_AUTORIZACAO IS NULL",autorizacao,cobranca);
    }
    public void atualizarProfissao(String profissao) throws SQLException {
        dao.alterar("UPDATE PESSOA SET PROFISSAO=? WHERE ID_PESSOA=?",profissao,operador);
    }
    public List<Map<String,Object>> planos() throws SQLException {
        equipe();
        return dao.pesquisar("SELECT * FROM PLANO WHERE ID_ACADEMIA=? ORDER BY NOME",unidade);
    }
    public void pagar(Pagamento pagamento) throws SQLException {
        equipe();
        dao.valor("SELECT b.ID_COBRANCA FROM COBRANCA b JOIN CONTRATO c USING(ID_CONTRATO) WHERE b.ID_COBRANCA=? AND c.ID_ACADEMIA=?",pagamento.getIdCobranca(),unidade);
        new PagamentoDAO().inserir(conexao,pagamento);
    }
    public void cadastrarBeneficiario(Beneficiario b) throws SQLException {
        exigir("GESTOR"); new BeneficiarioDAO().inserir(conexao,b);
    }
    public void despesa(Despesa d) throws SQLException {
        exigir("GESTOR"); d.setIdAcademia(unidade); new DespesaDAO().inserir(conexao,d);
    }
    public void baixar(BaixaDespesa baixa) throws SQLException {
        exigir("GESTOR"); baixa.setIdAcademia(unidade); baixa.setIdGestor(operador);
        new BaixaDespesaDAO().inserir(conexao,baixa);
    }
    public void iniciarAtuacao(Atuacao nova) throws SQLException {
        exigir("GESTOR");
        nova.setIdAcademia(unidade);
        if (nova.getDataInicio().before((Date)dao.valor("SELECT CURRENT_DATE")))
            throw new IllegalArgumentException("A alteração de equipe não pode reescrever o histórico.");
        if (nova.getDataFim()!=null) throw new IllegalArgumentException("Registre o encerramento na substituição.");
        if ("GESTOR".equals(nova.getFuncao())) {
            Date anterior=Date.valueOf(nova.getDataInicio().toLocalDate().minusDays(1));
            dao.alterar("UPDATE ATUACAO SET DATA_FIM=? WHERE ID_ACADEMIA=? AND FUNCAO='GESTOR' AND DATA_FIM IS NULL AND DATA_INICIO<=? AND ID_PESSOA<>?",anterior,unidade,anterior,nova.getIdPessoa());
        }
        Number conflitos=(Number)dao.valor("SELECT COUNT(*) FROM ATUACAO WHERE ID_ACADEMIA=? AND FUNCAO=? AND (FUNCAO='GESTOR' OR ID_PESSOA=?) AND (DATA_FIM IS NULL OR DATA_FIM>=?)",unidade,nova.getFuncao(),nova.getIdPessoa(),nova.getDataInicio());
        if (conflitos.intValue()>0) throw new IllegalArgumentException("Períodos de atuação sobrepostos.");
        new AtuacaoDAO().inserir(conexao,nova);
    }
    public void encerrarColaborador(int id,Date fim) throws SQLException {
        exigir("GESTOR");
        if (fim.before((Date)dao.valor("SELECT CURRENT_DATE"))) throw new IllegalArgumentException("Encerramento retroativo.");
        dao.alterar("UPDATE ATUACAO SET DATA_FIM=? WHERE ID_ATUACAO=? AND ID_ACADEMIA=? AND FUNCAO='COLABORADOR' AND DATA_FIM IS NULL AND DATA_INICIO<=?",fim,id,unidade,fim);
        Number outros=(Number)dao.valor("SELECT COUNT(*) FROM ATUACAO WHERE ID_ACADEMIA=? AND FUNCAO='COLABORADOR' AND DATA_INICIO<=DATE_ADD(?, INTERVAL 1 DAY) AND DATA_FIM IS NULL",unidade,fim);
        if (outros.intValue()==0) throw new IllegalArgumentException("É necessário manter colaborador na unidade.");
    }
    public List<Map<String,Object>> aulas() throws SQLException {
        exigir("ALUNO","COLABORADOR","GESTOR");
        return dao.pesquisar("SELECT a.*,v.VAGAS_DISPONIVEIS FROM AULA a JOIN VW_VAGAS v USING(ID_AULA) WHERE a.ID_ACADEMIA=? ORDER BY a.INICIO",unidade);
    }
    public List<Map<String,Object>> financeiro(int tipo, Date inicio, Date fim) throws SQLException {
        exigir("GESTOR");
        if (fim.before(inicio)) throw new IllegalArgumentException("Intervalo inválido.");
        if (tipo==1) return dao.pesquisar("SELECT b.* FROM VW_COBRANCA b JOIN CONTRATO c USING(ID_CONTRATO) WHERE c.ID_ACADEMIA=? AND b.DATA_PAGAMENTO BETWEEN ? AND ?",unidade,inicio,fim);
        if (tipo==2) return dao.pesquisar("SELECT * FROM VW_DESPESAS WHERE ID_ACADEMIA=? AND DATA_PAGAMENTO BETWEEN ? AND ?",unidade,inicio,fim);
        if (tipo==3) return dao.pesquisar("SELECT * FROM VW_DESPESAS WHERE ID_ACADEMIA=? AND DATA_PAGAMENTO IS NULL AND VENCIMENTO BETWEEN ? AND ?",unidade,inicio,fim);
        throw new IllegalArgumentException("Relatório inválido.");
    }
}
