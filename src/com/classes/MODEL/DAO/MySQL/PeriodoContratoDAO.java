package com.classes.MODEL.DAO.MySQL;

import java.sql.*;
import com.classes.MODEL.DTO.PeriodoContrato;

public class PeriodoContratoDAO implements IPersistencia<PeriodoContrato> {
    public boolean inserir(Connection conexao, PeriodoContrato registro) throws SQLException {
        String sql = "INSERT INTO PERIODO_CONTRATO (ID_PERIODO, ID_CONTRATO, NUMERO_PERIODO, DATA_INICIO, DURACAO_MESES, VALOR_ACORDADO, ATIVO)"
                   + " VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setObject(1, registro.getIdPeriodo());
            comando.setObject(2, registro.getIdContrato());
            comando.setObject(3, registro.getNumeroPeriodo());
            comando.setObject(4, registro.getDataInicio());
            comando.setObject(5, registro.getDuracaoMeses());
            comando.setObject(6, registro.getValorAcordado());
            comando.setObject(7, registro.getAtivo());
            return comando.executeUpdate() == 1;
        }
    }
}
