package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class CheckInBO extends ContextoUnidadeBO {
    public CheckInBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
    }

    public void checkIn(CheckIn registro) throws SQLException {
        if (registro.getIdPessoa()!=operador) equipe();
        else exigir("GESTOR","COLABORADOR","ALUNO");
        registro.setIdAcademia(unidade);
        new CheckInDAO().inserir(conexao,registro);
    }

    public void cancelarCheckIn(int aula,int pessoa) throws SQLException {
        if (pessoa!=operador) equipe();
        dao.alterar("UPDATE CHECK_IN SET CANCELADO_EM=CURRENT_TIMESTAMP WHERE ID_AULA=? AND ID_ACADEMIA=? AND ID_PESSOA=? AND CANCELADO_EM IS NULL",aula,unidade,pessoa);
    }
}
