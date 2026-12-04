package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class AvaliacaoBO extends ContextoUnidadeBO {
    public AvaliacaoBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
    }

    public void avaliar(Avaliacao ficha, List<OcorrenciaSaude> ocorrencias) throws SQLException {
        equipe();
        ficha.setIdAcademia(unidade);
        ficha.setIdResponsavelCadastro(operador);
        new AvaliacaoDAO().inserir(conexao,ficha);
        new OcorrenciaSaudeBO(conexao, unidade, operador).gravarOcorrencias(ficha, ocorrencias);
    }

    public List<Map<String,Object>> historico(int pessoa) throws SQLException {
        if (pessoa != operador) equipe();
        else exigir("ALUNO","GESTOR","COLABORADOR");
        return dao.pesquisar("SELECT a.*, o.ORIGEM, o.DESCRICAO FROM VW_HISTORICO_AVALIACOES a LEFT JOIN OCORRENCIA_SAUDE o USING(ID_AVALIACAO) WHERE a.ID_ACADEMIA=? AND a.ID_PESSOA=? ORDER BY DATA_AVALIACAO DESC",unidade,pessoa);
    }
}
