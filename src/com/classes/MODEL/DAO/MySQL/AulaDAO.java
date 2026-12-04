package com.classes.MODEL.DAO.MySQL;

import java.sql.*;
import com.classes.MODEL.DTO.Aula;

public class AulaDAO implements IPersistencia<Aula> {
    public boolean inserir(Connection conexao, Aula registro) throws SQLException {
        String sql = "INSERT INTO AULA (ID_AULA, ID_ACADEMIA, INICIO, DURACAO_MINUTOS, CAPACIDADE, ANTECEDENCIA_CANCELAMENTO_MINUTOS)"
                   + " VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setObject(1, registro.getIdAula());
            comando.setObject(2, registro.getIdAcademia());
            comando.setObject(3, registro.getInicio());
            comando.setObject(4, registro.getDuracaoMinutos());
            comando.setObject(5, registro.getCapacidade());
            comando.setObject(6, registro.getAntecedenciaCancelamentoMinutos());
            return comando.executeUpdate() == 1;
        }
    }
}
