package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class AtuacaoBO extends ContextoUnidadeBO {
    public AtuacaoBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
    }

    public void iniciarAtuacao(Atuacao nova) throws SQLException {
        exigir("GESTOR");
        nova.setIdAcademia(unidade);
        if (nova.getDataInicio().before((Date)dao.valor("SELECT CURRENT_DATE")))
            throw new IllegalArgumentException("A alteração de equipe não pode reescrever o histórico.");
        if (nova.getDataFim()!=null) throw new IllegalArgumentException("Registre o encerramento na substituição.");
        if ("GESTOR".equals(nova.getFuncao())) {
            Date anterior=Date.valueOf(nova.getDataInicio().toLocalDate().minusDays(1));
            dao.alterar("UPDATE ATUACAO SET DATA_FIM=? WHERE ID_ACADEMIA=? AND FUNCAO='GESTOR' AND DATA_FIM IS NULL AND DATA_INICIO<=? AND ID_PESSOA<>?",anterior,unidade,anterior,nova.getIdPessoa());
        }
        Number conflitos=(Number)dao.valor("SELECT COUNT(*) FROM ATUACAO WHERE ID_ACADEMIA=? AND FUNCAO=? AND (FUNCAO='GESTOR' OR ID_PESSOA=?) AND (DATA_FIM IS NULL OR DATA_FIM>=?)",unidade,nova.getFuncao(),nova.getIdPessoa(),nova.getDataInicio());
        if (conflitos.intValue()>0) throw new IllegalArgumentException("Períodos de atuação sobrepostos.");
        new AtuacaoDAO().inserir(conexao,nova);
    }

    public void encerrarColaborador(int id,Date fim) throws SQLException {
        exigir("GESTOR");
        if (fim.before((Date)dao.valor("SELECT CURRENT_DATE"))) throw new IllegalArgumentException("Encerramento retroativo.");
        dao.alterar("UPDATE ATUACAO SET DATA_FIM=? WHERE ID_ATUACAO=? AND ID_ACADEMIA=? AND FUNCAO='COLABORADOR' AND DATA_FIM IS NULL AND DATA_INICIO<=?",fim,id,unidade,fim);
        Number outros=(Number)dao.valor("SELECT COUNT(*) FROM ATUACAO WHERE ID_ACADEMIA=? AND FUNCAO='COLABORADOR' AND DATA_INICIO<=DATE_ADD(?, INTERVAL 1 DAY) AND DATA_FIM IS NULL",unidade,fim);
        if (outros.intValue()==0) throw new IllegalArgumentException("É necessário manter colaborador na unidade.");
    }
}
