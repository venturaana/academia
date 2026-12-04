package com.classes.MODEL.DAO.MySQL;

import java.sql.*;
import com.classes.MODEL.DTO.Vinculo;

public class VinculoDAO implements IPersistencia<Vinculo> {
    public boolean inserir(Connection conexao, Vinculo registro) throws SQLException {
        String sql = "INSERT INTO VINCULO (ID_ACADEMIA, ID_PESSOA)"
                   + " VALUES (?, ?)";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setObject(1, registro.getIdAcademia());
            comando.setObject(2, registro.getIdPessoa());
            return comando.executeUpdate() == 1;
        }
    }
}
