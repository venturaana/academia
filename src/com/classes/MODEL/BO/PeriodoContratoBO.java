package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class PeriodoContratoBO extends ContextoUnidadeBO {
    public PeriodoContratoBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
    }

    void gravarPeriodo(PeriodoContrato periodo,List<Cobranca> parcelas) throws SQLException {
        int contrato = periodo.getIdContrato();
        Number meses = (Number)dao.valor("SELECT p.DURACAO_MESES FROM CONTRATO c JOIN PLANO p ON p.ID_PLANO=c.ID_PLANO AND p.ID_ACADEMIA=c.ID_ACADEMIA WHERE c.ID_CONTRATO=? AND c.ID_ACADEMIA=?",contrato,unidade);
        periodo.setDuracaoMeses(meses.intValue());
        periodo.setAtivo(true);
        BigDecimal total = BigDecimal.ZERO;
        for (Cobranca parcela : parcelas) total = total.add(parcela.getValor().setScale(2,java.math.RoundingMode.UNNECESSARY));
        if (parcelas.isEmpty() || total.compareTo(periodo.getValorAcordado())!=0)
            throw new IllegalArgumentException("A soma das parcelas deve corresponder ao valor do período.");
        new PeriodoContratoDAO().inserir(conexao,periodo);
        new CobrancaBO(conexao, unidade, operador).gravarParcelas(periodo, parcelas);
    }
}
