package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class FinanceiroBO extends ContextoUnidadeBO {
    public FinanceiroBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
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
