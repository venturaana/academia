package com.classes.MODEL.DAO.MySQL;

import java.sql.*;
import com.classes.MODEL.DTO.CheckIn;

public class CheckInDAO implements IPersistencia<CheckIn> {
    public boolean inserir(Connection conexao, CheckIn registro) throws SQLException {
        String sql = "INSERT INTO CHECK_IN (ID_AULA, ID_ACADEMIA, ID_PESSOA, ID_CONTRATO, ID_PERIODO)"
                   + " VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setObject(1, registro.getIdAula());
            comando.setObject(2, registro.getIdAcademia());
            comando.setObject(3, registro.getIdPessoa());
            comando.setObject(4, registro.getIdContrato());
            comando.setObject(5, registro.getIdPeriodo());
            return comando.executeUpdate() == 1;
        }
    }
}
