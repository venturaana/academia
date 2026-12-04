package com.classes.MODEL.DTO;

import java.sql.Date;
import java.sql.Timestamp;
import java.math.BigDecimal;

public class BaixaDespesa {
    private Integer idDespesa;
    private Integer idAcademia;
    private Integer idGestor;
    private Date dataPagamento;
    private BigDecimal valorPago;
    private String forma;

    public Integer getIdDespesa() { return idDespesa; }
    public void setIdDespesa(Integer idDespesa) { this.idDespesa = idDespesa; }

    public Integer getIdAcademia() { return idAcademia; }
    public void setIdAcademia(Integer idAcademia) { this.idAcademia = idAcademia; }

    public Integer getIdGestor() { return idGestor; }
    public void setIdGestor(Integer idGestor) { this.idGestor = idGestor; }

    public Date getDataPagamento() { return dataPagamento; }
    public void setDataPagamento(Date dataPagamento) { this.dataPagamento = dataPagamento; }

    public BigDecimal getValorPago() { return valorPago; }
    public void setValorPago(BigDecimal valorPago) { this.valorPago = valorPago; }

    public String getForma() { return forma; }
    public void setForma(String forma) { this.forma = forma; }
}
