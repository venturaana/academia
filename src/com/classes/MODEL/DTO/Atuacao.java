package com.classes.MODEL.DTO;

import java.sql.Date;
import java.sql.Timestamp;
import java.math.BigDecimal;

public class Atuacao {
    private Integer idAtuacao;
    private Integer idAcademia;
    private Integer idPessoa;
    private String funcao;
    private Date dataInicio;
    private Date dataFim;

    public Integer getIdAtuacao() { return idAtuacao; }
    public void setIdAtuacao(Integer idAtuacao) { this.idAtuacao = idAtuacao; }

    public Integer getIdAcademia() { return idAcademia; }
    public void setIdAcademia(Integer idAcademia) { this.idAcademia = idAcademia; }

    public Integer getIdPessoa() { return idPessoa; }
    public void setIdPessoa(Integer idPessoa) { this.idPessoa = idPessoa; }

    public String getFuncao() { return funcao; }
    public void setFuncao(String funcao) { this.funcao = funcao; }

    public Date getDataInicio() { return dataInicio; }
    public void setDataInicio(Date dataInicio) { this.dataInicio = dataInicio; }

    public Date getDataFim() { return dataFim; }
    public void setDataFim(Date dataFim) { this.dataFim = dataFim; }
}
