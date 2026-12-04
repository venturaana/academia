package com.classes.MODEL.DAO.MySQL;

import java.sql.*;
import com.classes.MODEL.DTO.BaixaDespesa;

public class BaixaDespesaDAO implements IPersistencia<BaixaDespesa> {
    public boolean inserir(Connection conexao, BaixaDespesa registro) throws SQLException {
        String sql = "INSERT INTO BAIXA_DESPESA (ID_DESPESA, ID_ACADEMIA, ID_GESTOR, DATA_PAGAMENTO, VALOR_PAGO, FORMA)"
                   + " VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setObject(1, registro.getIdDespesa());
            comando.setObject(2, registro.getIdAcademia());
            comando.setObject(3, registro.getIdGestor());
            comando.setObject(4, registro.getDataPagamento());
            comando.setObject(5, registro.getValorPago());
            comando.setObject(6, registro.getForma());
            return comando.executeUpdate() == 1;
        }
    }
}
