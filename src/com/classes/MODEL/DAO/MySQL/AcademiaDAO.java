package com.classes.MODEL.DAO.MySQL;

import java.sql.*;
import com.classes.MODEL.DTO.Academia;

public class AcademiaDAO implements IPersistencia<Academia> {
    public boolean inserir(Connection conexao, Academia registro) throws SQLException {
        String sql = "INSERT INTO ACADEMIA (ID_ACADEMIA, NOME)"
                   + " VALUES (?, ?)";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setObject(1, registro.getIdAcademia());
            comando.setObject(2, registro.getNome());
            return comando.executeUpdate() == 1;
        }
    }
}
