package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class BeneficiarioBO extends ContextoUnidadeBO {
    public BeneficiarioBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
    }

    public void cadastrarBeneficiario(Beneficiario b) throws SQLException {
        exigir("GESTOR"); new BeneficiarioDAO().inserir(conexao,b);
    }
}
