package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class UnidadeBO extends ContextoUnidadeBO {
    public UnidadeBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
    }

    public void cadastrarPessoa(Pessoa pessoa) throws SQLException {
        new PessoaBO(conexao, unidade, operador).cadastrarPessoa(pessoa);
    }

    public void atualizarProfissao(String profissao) throws SQLException {
        new PessoaBO(conexao, unidade, operador).atualizarProfissao(profissao);
    }

    public void vincular(int pessoa) throws SQLException {
        new VinculoBO(conexao, unidade, operador).vincular(pessoa);
    }

    public void cadastrarPlano(Plano plano) throws SQLException {
        new PlanoBO(conexao, unidade, operador).cadastrarPlano(plano);
    }

    public List<Map<String,Object>> planos() throws SQLException {
        return new PlanoBO(conexao, unidade, operador).planos();
    }

    public void cadastrarAula(Aula aula) throws SQLException {
        new AulaBO(conexao, unidade, operador).cadastrarAula(aula);
    }

    public List<Map<String,Object>> aulas() throws SQLException {
        return new AulaBO(conexao, unidade, operador).aulas();
    }

    public void avaliar(Avaliacao ficha, List<OcorrenciaSaude> ocorrencias) throws SQLException {
        new AvaliacaoBO(conexao, unidade, operador).avaliar(ficha, ocorrencias);
    }

    public List<Map<String,Object>> historico(int pessoa) throws SQLException {
        return new AvaliacaoBO(conexao, unidade, operador).historico(pessoa);
    }

    public void checkIn(CheckIn registro) throws SQLException {
        new CheckInBO(conexao, unidade, operador).checkIn(registro);
    }

    public void cancelarCheckIn(int aula,int pessoa) throws SQLException {
        new CheckInBO(conexao, unidade, operador).cancelarCheckIn(aula, pessoa);
    }

    public void vender(Contrato contrato, PeriodoContrato periodo, List<Cobranca> parcelas) throws SQLException {
        new ContratoBO(conexao, unidade, operador).vender(contrato, periodo, parcelas);
    }

    public void renovar(PeriodoContrato periodo,List<Cobranca> parcelas) throws SQLException {
        new ContratoBO(conexao, unidade, operador).renovar(periodo, parcelas);
    }

    public void renovarComRecorrencia(int contrato, int autorizacao, int idPeriodo, int primeiroId, Date vencimento, int quantidade) throws SQLException {
        new ContratoBO(conexao, unidade, operador).renovarComRecorrencia(contrato, autorizacao, idPeriodo, primeiroId, vencimento, quantidade);
    }

    public void associarRecorrencia(int cobranca, int autorizacao) throws SQLException {
        new CobrancaBO(conexao, unidade, operador).associarRecorrencia(cobranca, autorizacao);
    }

    public void autorizar(AutorizacaoRecorrencia a) throws SQLException {
        new AutorizacaoRecorrenciaBO(conexao, unidade, operador).autorizar(a);
    }

    public void cancelarAutorizacao(int id) throws SQLException {
        new AutorizacaoRecorrenciaBO(conexao, unidade, operador).cancelarAutorizacao(id);
    }

    public void pagar(Pagamento pagamento) throws SQLException {
        new PagamentoBO(conexao, unidade, operador).pagar(pagamento);
    }

    public void cadastrarBeneficiario(Beneficiario b) throws SQLException {
        new BeneficiarioBO(conexao, unidade, operador).cadastrarBeneficiario(b);
    }

    public void despesa(Despesa d) throws SQLException {
        new DespesaBO(conexao, unidade, operador).despesa(d);
    }

    public void baixar(BaixaDespesa baixa) throws SQLException {
        new BaixaDespesaBO(conexao, unidade, operador).baixar(baixa);
    }

    public void iniciarAtuacao(Atuacao nova) throws SQLException {
        new AtuacaoBO(conexao, unidade, operador).iniciarAtuacao(nova);
    }

    public void encerrarColaborador(int id,Date fim) throws SQLException {
        new AtuacaoBO(conexao, unidade, operador).encerrarColaborador(id, fim);
    }

    public List<Map<String,Object>> financeiro(int tipo, Date inicio, Date fim) throws SQLException {
        return new FinanceiroBO(conexao, unidade, operador).financeiro(tipo, inicio, fim);
    }
}
