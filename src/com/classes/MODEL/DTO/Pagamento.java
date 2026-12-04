package com.classes.MODEL.DTO;

import java.sql.Date;
import java.sql.Timestamp;
import java.math.BigDecimal;

public class Pagamento {
    private Integer idCobranca;
    private Date dataPagamento;
    private String forma;
    private Integer quantidadeParcelas;

    public Integer getIdCobranca() { return idCobranca; }
    public void setIdCobranca(Integer idCobranca) { this.idCobranca = idCobranca; }

    public Date getDataPagamento() { return dataPagamento; }
    public void setDataPagamento(Date dataPagamento) { this.dataPagamento = dataPagamento; }

    public String getForma() { return forma; }
    public void setForma(String forma) { this.forma = forma; }

    public Integer getQuantidadeParcelas() { return quantidadeParcelas; }
    public void setQuantidadeParcelas(Integer quantidadeParcelas) { this.quantidadeParcelas = quantidadeParcelas; }
}
