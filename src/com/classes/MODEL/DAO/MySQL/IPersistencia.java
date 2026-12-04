package com.classes.MODEL.DAO.MySQL;
import java.sql.*;
public interface IPersistencia<T> {
    boolean inserir(Connection conexao, T registro) throws SQLException;
}
