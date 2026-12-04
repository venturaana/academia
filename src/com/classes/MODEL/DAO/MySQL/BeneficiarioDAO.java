package com.classes.MODEL.DAO.MySQL;

import java.sql.*;
import com.classes.MODEL.DTO.Beneficiario;

public class BeneficiarioDAO implements IPersistencia<Beneficiario> {
    public boolean inserir(Connection conexao, Beneficiario registro) throws SQLException {
        String sql = "INSERT INTO BENEFICIARIO (ID_BENEFICIARIO, NOME, CNPJ)"
                   + " VALUES (?, ?, ?)";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setObject(1, registro.getIdBeneficiario());
            comando.setObject(2, registro.getNome());
            comando.setObject(3, registro.getCnpj());
            return comando.executeUpdate() == 1;
        }
    }
}
