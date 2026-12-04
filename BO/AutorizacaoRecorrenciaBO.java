package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class AutorizacaoRecorrenciaBO extends ContextoUnidadeBO {
    public AutorizacaoRecorrenciaBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
    }

    void validarRecorrencia(Cobranca parcela) throws SQLException {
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
        equipe(); new ContratoBO(conexao, unidade, operador).validarContrato(a.getIdContrato()); new AutorizacaoRecorrenciaDAO().inserir(conexao,a);
    }

    public void cancelarAutorizacao(int id) throws SQLException {
        equipe();
        dao.alterar("UPDATE AUTORIZACAO_RECORRENCIA a JOIN CONTRATO c USING(ID_CONTRATO) SET a.DATA_CANCELAMENTO=CURRENT_DATE WHERE a.ID_AUTORIZACAO=? AND c.ID_ACADEMIA=? AND a.DATA_CANCELAMENTO IS NULL",id,unidade);
    }
}
