package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class DespesaBO extends ContextoUnidadeBO {
    public DespesaBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
    }

    public void despesa(Despesa d) throws SQLException {
        exigir("GESTOR"); d.setIdAcademia(unidade); new DespesaDAO().inserir(conexao,d);
    }
}
