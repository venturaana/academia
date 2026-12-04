package com.classes.MODEL.DTO;

import java.sql.Date;
import java.sql.Timestamp;
import java.math.BigDecimal;

public class OcorrenciaSaude {
    private Integer idOcorrencia;
    private Integer idAvaliacao;
    private String origem;
    private String descricao;

    public Integer getIdOcorrencia() { return idOcorrencia; }
    public void setIdOcorrencia(Integer idOcorrencia) { this.idOcorrencia = idOcorrencia; }

    public Integer getIdAvaliacao() { return idAvaliacao; }
    public void setIdAvaliacao(Integer idAvaliacao) { this.idAvaliacao = idAvaliacao; }

    public String getOrigem() { return origem; }
    public void setOrigem(String origem) { this.origem = origem; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
}
