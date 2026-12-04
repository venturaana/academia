package com.classes.MODEL.DAO.MySQL;
import java.sql.*;
import java.util.*;
public class ConsultaDAO {
    private final Connection conexao;
    public ConsultaDAO(Connection conexao) { this.conexao = conexao; }
    private PreparedStatement preparar(String sql, Object... parametros) throws SQLException {
        PreparedStatement comando = conexao.prepareStatement(sql);
        for (int i = 0; i < parametros.length; i++) comando.setObject(i+1, parametros[i]);
        return comando;
    }
    public List<Map<String,Object>> pesquisar(String sql, Object... parametros) throws SQLException {
        List<Map<String,Object>> lista = new ArrayList<>();
        try (PreparedStatement comando = preparar(sql,parametros); ResultSet rs = comando.executeQuery()) {
            while (rs.next()) {
                Map<String,Object> linha = new LinkedHashMap<>();
                for (int i=1; i<=rs.getMetaData().getColumnCount(); i++)
                    linha.put(rs.getMetaData().getColumnLabel(i), rs.getObject(i));
                lista.add(linha);
            }
        }
        return lista;
    }
    public Object valor(String sql, Object... parametros) throws SQLException {
        List<Map<String,Object>> lista = pesquisar(sql,parametros);
        if (lista.isEmpty()) throw new IllegalArgumentException("Registro não encontrado na unidade.");
        return lista.get(0).values().iterator().next();
    }
    public void alterar(String sql, Object... parametros) throws SQLException {
        try (PreparedStatement comando = preparar(sql,parametros)) {
            if (comando.executeUpdate()!=1) throw new IllegalArgumentException("Registro indisponível para alteração.");
        }
    }
}
