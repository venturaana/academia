package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class AulaBO extends ContextoUnidadeBO {
    public AulaBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
    }

    public void cadastrarAula(Aula aula) throws SQLException {
        equipe();
        aula.setIdAcademia(unidade);
        new AulaDAO().inserir(conexao,aula);
    }

    public List<Map<String,Object>> aulas() throws SQLException {
        exigir("ALUNO","COLABORADOR","GESTOR");
        return dao.pesquisar("SELECT a.*,v.VAGAS_DISPONIVEIS FROM AULA a JOIN VW_VAGAS v USING(ID_AULA) WHERE a.ID_ACADEMIA=? ORDER BY a.INICIO",unidade);
    }
}
