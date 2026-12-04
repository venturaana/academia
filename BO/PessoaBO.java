package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class PessoaBO extends ContextoUnidadeBO {
    public PessoaBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
    }

    public void cadastrarPessoa(Pessoa pessoa) throws SQLException {
        equipe();
        new PessoaDAO().inserir(conexao,pessoa);
        new VinculoBO(conexao, unidade, operador).vincular(pessoa.getIdPessoa());
        new EnderecoBO(conexao, unidade, operador).gravarEnderecos(pessoa);
    }

    public void atualizarProfissao(String profissao) throws SQLException {
        dao.alterar("UPDATE PESSOA SET PROFISSAO=? WHERE ID_PESSOA=?",profissao,operador);
    }
}
