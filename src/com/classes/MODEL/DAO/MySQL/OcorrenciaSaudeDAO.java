package com.classes.MODEL.DAO.MySQL;

import java.sql.*;
import com.classes.MODEL.DTO.OcorrenciaSaude;

public class OcorrenciaSaudeDAO implements IPersistencia<OcorrenciaSaude> {
    public boolean inserir(Connection conexao, OcorrenciaSaude registro) throws SQLException {
        String sql = "INSERT INTO OCORRENCIA_SAUDE (ID_OCORRENCIA, ID_AVALIACAO, ORIGEM, DESCRICAO)"
                   + " VALUES (?, ?, ?, ?)";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setObject(1, registro.getIdOcorrencia());
            comando.setObject(2, registro.getIdAvaliacao());
            comando.setObject(3, registro.getOrigem());
            comando.setObject(4, registro.getDescricao());
            return comando.executeUpdate() == 1;
        }
    }
}
