package com.classes.MODEL.BO;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.*;

public class OcorrenciaSaudeBO extends ContextoUnidadeBO {
    public OcorrenciaSaudeBO(Connection conexao, int unidade, int operador) {
        super(conexao, unidade, operador);
    }

    void gravarOcorrencias(Avaliacao ficha, List<OcorrenciaSaude> ocorrencias) throws SQLException {
        for (OcorrenciaSaude item : ocorrencias) {
            item.setIdAvaliacao(ficha.getIdAvaliacao());
            new OcorrenciaSaudeDAO().inserir(conexao,item);
        }
    }
}
