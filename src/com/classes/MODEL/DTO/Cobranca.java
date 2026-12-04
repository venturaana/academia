package com.classes.MODEL.DTO;

import java.sql.Date;
import java.sql.Timestamp;
import java.math.BigDecimal;

public class Cobranca {
    private Integer idCobranca;
    private Integer idContrato;
    private Integer idPeriodo;
    private Integer idAutorizacao;
    private Integer numeroParcela;
    private Date vencimento;
    private BigDecimal valor;

    public Integer getIdCobranca() { return idCobranca; }
    public void setIdCobranca(Integer idCobranca) { this.idCobranca = idCobranca; }

    public Integer getIdContrato() { return idContrato; }
    public void setIdContrato(Integer idContrato) { this.idContrato = idContrato; }

    public Integer getIdPeriodo() { return idPeriodo; }
    public void setIdPeriodo(Integer idPeriodo) { this.idPeriodo = idPeriodo; }

    public Integer getIdAutorizacao() { return idAutorizacao; }
    public void setIdAutorizacao(Integer idAutorizacao) { this.idAutorizacao = idAutorizacao; }

    public Integer getNumeroParcela() { return numeroParcela; }
    public void setNumeroParcela(Integer numeroParcela) { this.numeroParcela = numeroParcela; }

    public Date getVencimento() { return vencimento; }
    public void setVencimento(Date vencimento) { this.vencimento = vencimento; }

    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
}
