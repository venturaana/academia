package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class ContratoBO extends ContextoUnidadeBO {
    public ContratoBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
    }

    public void vender(Contrato contrato, PeriodoContrato periodo, List<Cobranca> parcelas) throws SQLException {
        equipe();
        contrato.setIdAcademia(unidade);
        new ContratoDAO().inserir(conexao,contrato);
        periodo.setIdContrato(contrato.getIdContrato());
        periodo.setNumeroPeriodo(1);
        if (periodo.getDataInicio().before(contrato.getDataContratacao())) throw new IllegalArgumentException("Início anterior à contratação.");
        new PeriodoContratoBO(conexao, unidade, operador).gravarPeriodo(periodo,parcelas);
    }

    public void renovar(PeriodoContrato periodo,List<Cobranca> parcelas) throws SQLException {
        equipe();
        validarContrato(periodo.getIdContrato());
        Map<String,Object> ultimo = dao.pesquisar("SELECT NUMERO_PERIODO, DATA_FIM FROM PERIODO_CONTRATO WHERE ID_CONTRATO=? ORDER BY NUMERO_PERIODO DESC LIMIT 1",periodo.getIdContrato()).get(0);
        periodo.setNumeroPeriodo(((Number)ultimo.get("NUMERO_PERIODO")).intValue()+1);
        periodo.setDataInicio(Date.valueOf(((Date)ultimo.get("DATA_FIM")).toLocalDate().plusDays(1)));
        new PeriodoContratoBO(conexao, unidade, operador).gravarPeriodo(periodo,parcelas);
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

    void validarContrato(int contrato) throws SQLException {
        dao.valor("SELECT ID_CONTRATO FROM CONTRATO WHERE ID_CONTRATO=? AND ID_ACADEMIA=?",contrato,unidade);
    }
}
