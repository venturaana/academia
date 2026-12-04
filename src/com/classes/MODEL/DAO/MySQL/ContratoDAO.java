package com.classes.MODEL.DAO.MySQL;

import java.sql.*;
import com.classes.MODEL.DTO.Contrato;

public class ContratoDAO implements IPersistencia<Contrato> {
    public boolean inserir(Connection conexao, Contrato registro) throws SQLException {
        String sql = "INSERT INTO CONTRATO (ID_CONTRATO, ID_ACADEMIA, ID_PESSOA, ID_PLANO, DATA_CONTRATACAO)"
                   + " VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setObject(1, registro.getIdContrato());
            comando.setObject(2, registro.getIdAcademia());
            comando.setObject(3, registro.getIdPessoa());
            comando.setObject(4, registro.getIdPlano());
            comando.setObject(5, registro.getDataContratacao());
            return comando.executeUpdate() == 1;
        }
    }
}
