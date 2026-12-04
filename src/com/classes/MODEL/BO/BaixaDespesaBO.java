package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class BaixaDespesaBO extends ContextoUnidadeBO {
    public BaixaDespesaBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
    }

    public void baixar(BaixaDespesa baixa) throws SQLException {
        exigir("GESTOR"); baixa.setIdAcademia(unidade); baixa.setIdGestor(operador);
        new BaixaDespesaDAO().inserir(conexao,baixa);
    }
}
