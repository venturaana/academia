package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class PlanoBO extends ContextoUnidadeBO {
    public PlanoBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
    }

    public void cadastrarPlano(Plano plano) throws SQLException {
        exigir("GESTOR");
        plano.setIdAcademia(unidade);
        new PlanoDAO().inserir(conexao,plano);
    }

    public List<Map<String,Object>> planos() throws SQLException {
        equipe();
        return dao.pesquisar("SELECT * FROM PLANO WHERE ID_ACADEMIA=? ORDER BY NOME",unidade);
    }
}
