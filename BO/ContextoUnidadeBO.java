package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

abstract class ContextoUnidadeBO {
    protected final Connection conexao;
    protected final ConsultaDAO dao;
    protected final int unidade, operador;

    protected ContextoUnidadeBO(Connection conexao, int unidade, int operador) {
        this.conexao = conexao;
        this.dao = new ConsultaDAO(conexao);
        this.unidade = unidade;
        this.operador = operador;
    }

    public String perfil() throws SQLException {
        return dao.valor("SELECT PERFIL FROM VW_PERFIL_EFETIVO WHERE ID_ACADEMIA=? AND ID_PESSOA=?",unidade,operador).toString();
    }
    protected void exigir(String... permitidos) throws SQLException {
        bloquearUnidade();
        if (!Arrays.asList(permitidos).contains(perfil())) throw new IllegalArgumentException("Perfil sem permissão nesta unidade.");
    }
    protected void equipe() throws SQLException { exigir("GESTOR","COLABORADOR"); }
    public void bloquearUnidade() throws SQLException {
        dao.valor("SELECT ID_ACADEMIA FROM ACADEMIA WHERE ID_ACADEMIA=? FOR UPDATE", unidade);
    }
}
