package com.classes.MODEL.DAO.MySQL;

import java.sql.*;
import com.classes.MODEL.DTO.Despesa;

public class DespesaDAO implements IPersistencia<Despesa> {
    public boolean inserir(Connection conexao, Despesa registro) throws SQLException {
        String sql = "INSERT INTO DESPESA (ID_DESPESA, ID_ACADEMIA, ID_BENEFICIARIO, VENCIMENTO, VALOR_ORIGINAL, NUMERO_NOTA_FISCAL, RECIBO)"
                   + " VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setObject(1, registro.getIdDespesa());
            comando.setObject(2, registro.getIdAcademia());
            comando.setObject(3, registro.getIdBeneficiario());
            comando.setObject(4, registro.getVencimento());
            comando.setObject(5, registro.getValorOriginal());
            comando.setObject(6, registro.getNumeroNotaFiscal());
            comando.setObject(7, registro.getRecibo());
            return comando.executeUpdate() == 1;
        }
    }
}
