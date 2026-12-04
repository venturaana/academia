package com.classes.MODEL.DTO;

import java.sql.Date;
import java.sql.Timestamp;
import java.math.BigDecimal;

public class AutorizacaoRecorrencia {
    private Integer idAutorizacao;
    private Integer idContrato;
    private BigDecimal valor;
    private Integer periodicidadeDias;
    private Integer periodicidadeMeses;
    private Date dataInicio;
    private Date dataFim;
    private Date dataCancelamento;

    public Integer getIdAutorizacao() { return idAutorizacao; }
    public void setIdAutorizacao(Integer idAutorizacao) { this.idAutorizacao = idAutorizacao; }

    public Integer getIdContrato() { return idContrato; }
    public void setIdContrato(Integer idContrato) { this.idContrato = idContrato; }

    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }

    public Integer getPeriodicidadeDias() { return periodicidadeDias; }
    public void setPeriodicidadeDias(Integer periodicidadeDias) { this.periodicidadeDias = periodicidadeDias; }

    public Integer getPeriodicidadeMeses() { return periodicidadeMeses; }
    public void setPeriodicidadeMeses(Integer periodicidadeMeses) { this.periodicidadeMeses = periodicidadeMeses; }

    public Date getDataInicio() { return dataInicio; }
    public void setDataInicio(Date dataInicio) { this.dataInicio = dataInicio; }

    public Date getDataFim() { return dataFim; }
    public void setDataFim(Date dataFim) { this.dataFim = dataFim; }

    public Date getDataCancelamento() { return dataCancelamento; }
    public void setDataCancelamento(Date dataCancelamento) { this.dataCancelamento = dataCancelamento; }
}
