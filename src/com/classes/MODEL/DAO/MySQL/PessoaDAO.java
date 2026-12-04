package com.classes.MODEL.DAO.MySQL;

import java.sql.*;
import com.classes.MODEL.DTO.Pessoa;

public class PessoaDAO implements IPersistencia<Pessoa> {
    public boolean inserir(Connection conexao, Pessoa registro) throws SQLException {
        String sql = """
                INSERT INTO PESSOA (NOME, SOBRENOME, CPF, EMAIL, NACIONALIDADE, DATA_NASCIMENTO,
                                    TELEFONE, PROFISSAO, GENERO)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (PreparedStatement comando = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            comando.setObject(1, registro.getNome());
            comando.setObject(2, registro.getSobrenome());
            comando.setObject(3, registro.getCpf());
            comando.setObject(4, registro.getEmail());
            comando.setObject(5, registro.getNacionalidade());
            comando.setObject(6, registro.getDataNascimento());
            comando.setObject(7, registro.getTelefone());
            comando.setObject(8, registro.getProfissao());
            comando.setObject(9, registro.getGenero());
            if (comando.executeUpdate() != 1) {
                throw new SQLException("Não foi possível inserir a pessoa.");
            }
            try (ResultSet chaves = comando.getGeneratedKeys()) {
                if (!chaves.next()) {
                    throw new SQLException("O MySQL não retornou o ID da pessoa.");
                }
                registro.setIdPessoa(chaves.getInt(1));
            }
            return true;
        } catch (SQLException erro) {
            if (erro.getErrorCode() == 1364) {
                throw new SQLException("Ative o ID automático executando bd/ativar-id-automatico-pessoa.sql no banco da Academia.",
                        erro.getSQLState(), erro.getErrorCode(), erro);
            }
            throw erro;
        }
    }
}
