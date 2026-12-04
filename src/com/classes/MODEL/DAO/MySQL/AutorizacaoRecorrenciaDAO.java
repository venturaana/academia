package com.classes.MODEL.DAO.MySQL;

import java.sql.*;
import com.classes.MODEL.DTO.AutorizacaoRecorrencia;

public class AutorizacaoRecorrenciaDAO implements IPersistencia<AutorizacaoRecorrencia> {
    public boolean inserir(Connection conexao, AutorizacaoRecorrencia registro) throws SQLException {
        String sql = "INSERT INTO AUTORIZACAO_RECORRENCIA (ID_AUTORIZACAO, ID_CONTRATO, VALOR, PERIODICIDADE_DIAS, PERIODICIDADE_MESES, DATA_INICIO, DATA_FIM, DATA_CANCELAMENTO)"
                   + " VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setObject(1, registro.getIdAutorizacao());
            comando.setObject(2, registro.getIdContrato());
            comando.setObject(3, registro.getValor());
            comando.setObject(4, registro.getPeriodicidadeDias());
            comando.setObject(5, registro.getPeriodicidadeMeses());
            comando.setObject(6, registro.getDataInicio());
            comando.setObject(7, registro.getDataFim());
            comando.setObject(8, registro.getDataCancelamento());
            return comando.executeUpdate() == 1;
        }
    }
}
