package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class EnderecoBO extends ContextoUnidadeBO {
    public EnderecoBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
    }

    void gravarEnderecos(Pessoa pessoa) throws SQLException {
        for (Endereco endereco : pessoa.getEnderecos()) {
            endereco.setIdPessoa(pessoa.getIdPessoa());
            new EnderecoDAO().inserir(conexao,endereco);
        }
    }
}
