package com.classes.MODEL.DAO.MySQL;

import java.sql.*;
import com.classes.MODEL.DTO.Atuacao;

public class AtuacaoDAO implements IPersistencia<Atuacao> {
    public boolean inserir(Connection conexao, Atuacao registro) throws SQLException {
        String sql = "INSERT INTO ATUACAO (ID_ATUACAO, ID_ACADEMIA, ID_PESSOA, FUNCAO, DATA_INICIO, DATA_FIM)"
                   + " VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setObject(1, registro.getIdAtuacao());
            comando.setObject(2, registro.getIdAcademia());
            comando.setObject(3, registro.getIdPessoa());
            comando.setObject(4, registro.getFuncao());
            comando.setObject(5, registro.getDataInicio());
            comando.setObject(6, registro.getDataFim());
            return comando.executeUpdate() == 1;
        }
    }
}
