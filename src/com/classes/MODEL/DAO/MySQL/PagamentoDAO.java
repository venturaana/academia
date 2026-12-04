package com.classes.MODEL.DAO.MySQL;

import java.sql.*;
import com.classes.MODEL.DTO.Pagamento;

public class PagamentoDAO implements IPersistencia<Pagamento> {
    public boolean inserir(Connection conexao, Pagamento registro) throws SQLException {
        String sql = "INSERT INTO PAGAMENTO (ID_COBRANCA, DATA_PAGAMENTO, FORMA, QUANTIDADE_PARCELAS)"
                   + " VALUES (?, ?, ?, ?)";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setObject(1, registro.getIdCobranca());
            comando.setObject(2, registro.getDataPagamento());
            comando.setObject(3, registro.getForma());
            comando.setObject(4, registro.getQuantidadeParcelas());
            return comando.executeUpdate() == 1;
        }
    }
}
