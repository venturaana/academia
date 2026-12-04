package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class PagamentoBO extends ContextoUnidadeBO {
    public PagamentoBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
    }

    public void pagar(Pagamento pagamento) throws SQLException {
        equipe();
        dao.valor("SELECT b.ID_COBRANCA FROM COBRANCA b JOIN CONTRATO c USING(ID_CONTRATO) WHERE b.ID_COBRANCA=? AND c.ID_ACADEMIA=?",pagamento.getIdCobranca(),unidade);
        new PagamentoDAO().inserir(conexao,pagamento);
    }
}
