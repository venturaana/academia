package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class CobrancaBO extends ContextoUnidadeBO {
    public CobrancaBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
    }

    void gravarParcelas(PeriodoContrato periodo, List<Cobranca> parcelas) throws SQLException {
        int contrato = periodo.getIdContrato();
        int numero = 0;
        for (Cobranca parcela : parcelas) {
            parcela.setIdContrato(contrato);
            parcela.setIdPeriodo(periodo.getIdPeriodo());
            parcela.setNumeroParcela(++numero);
            if (parcela.getIdAutorizacao()!=null) new AutorizacaoRecorrenciaBO(conexao, unidade, operador).validarRecorrencia(parcela);
            new CobrancaDAO().inserir(conexao,parcela);
        }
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
        new AutorizacaoRecorrenciaBO(conexao, unidade, operador).validarRecorrencia(parcela);
        dao.alterar("UPDATE COBRANCA SET ID_AUTORIZACAO=? WHERE ID_COBRANCA=? AND ID_AUTORIZACAO IS NULL",autorizacao,cobranca);
    }
}
