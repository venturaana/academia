package com.classes.MODEL.DAO.MySQL;

import java.sql.*;
import com.classes.MODEL.DTO.Endereco;

public class EnderecoDAO implements IPersistencia<Endereco> {
    public boolean inserir(Connection conexao, Endereco registro) throws SQLException {
        String sql = """
                INSERT INTO ENDERECO (ID_PESSOA, CEP, LOGRADOURO, NUMERO, ESTADO, PAIS)
                VALUES (?, ?, ?, ?, ?, ?)
                """;
        try (PreparedStatement comando = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            comando.setObject(1, registro.getIdPessoa());
            comando.setObject(2, registro.getCep());
            comando.setObject(3, registro.getLogradouro());
            comando.setObject(4, registro.getNumero());
            comando.setObject(5, registro.getEstado());
            comando.setObject(6, registro.getPais());
            if (comando.executeUpdate() != 1) {
                throw new SQLException("Não foi possível inserir o endereço.");
            }
            try (ResultSet chaves = comando.getGeneratedKeys()) {
                if (!chaves.next()) {
                    throw new SQLException("O MySQL não retornou o ID do endereço.");
                }
                registro.setIdEndereco(chaves.getInt(1));
            }
            return true;
        } catch (SQLException erro) {
            if (erro.getErrorCode() == 1364) {
                throw new SQLException("Ative o ID automático executando bd/ativar-id-automatico-endereco.sql no banco da Academia.",
                        erro.getSQLState(), erro.getErrorCode(), erro);
            }
            throw erro;
        }
    }
}
