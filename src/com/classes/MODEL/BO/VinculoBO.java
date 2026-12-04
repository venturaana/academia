package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class VinculoBO extends ContextoUnidadeBO {
    public VinculoBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
    }

    public void vincular(int pessoa) throws SQLException {
        equipe();
        Vinculo vinculo = new Vinculo();
        vinculo.setIdPessoa(pessoa);
        vinculo.setIdAcademia(unidade);
        new VinculoDAO().inserir(conexao,vinculo);
    }
}
