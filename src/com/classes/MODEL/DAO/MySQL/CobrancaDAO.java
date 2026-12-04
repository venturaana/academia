package com.classes.MODEL.DAO.MySQL;

import java.sql.*;
import com.classes.MODEL.DTO.Cobranca;

public class CobrancaDAO implements IPersistencia<Cobranca> {
    public boolean inserir(Connection conexao, Cobranca registro) throws SQLException {
        String sql = "INSERT INTO COBRANCA (ID_COBRANCA, ID_CONTRATO, ID_PERIODO, ID_AUTORIZACAO, NUMERO_PARCELA, VENCIMENTO, VALOR)"
                   + " VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setObject(1, registro.getIdCobranca());
            comando.setObject(2, registro.getIdContrato());
            comando.setObject(3, registro.getIdPeriodo());
            comando.setObject(4, registro.getIdAutorizacao());
            comando.setObject(5, registro.getNumeroParcela());
            comando.setObject(6, registro.getVencimento());
            comando.setObject(7, registro.getValor());
            return comando.executeUpdate() == 1;
        }
    }
}
