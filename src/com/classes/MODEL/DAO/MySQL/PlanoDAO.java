package com.classes.MODEL.DAO.MySQL;

import java.sql.*;
import com.classes.MODEL.DTO.Plano;

public class PlanoDAO implements IPersistencia<Plano> {
    public boolean inserir(Connection conexao, Plano registro) throws SQLException {
        String sql = "INSERT INTO PLANO (ID_PLANO, ID_ACADEMIA, NOME, DURACAO_MESES)"
                   + " VALUES (?, ?, ?, ?)";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setObject(1, registro.getIdPlano());
            comando.setObject(2, registro.getIdAcademia());
            comando.setObject(3, registro.getNome());
            comando.setObject(4, registro.getDuracaoMeses());
            return comando.executeUpdate() == 1;
        }
    }
}
