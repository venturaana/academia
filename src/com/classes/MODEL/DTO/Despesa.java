package com.classes.MODEL.DTO;

import java.sql.Date;
import java.sql.Timestamp;
import java.math.BigDecimal;

public class Despesa {
    private Integer idDespesa;
    private Integer idAcademia;
    private Integer idBeneficiario;
    private Date vencimento;
    private BigDecimal valorOriginal;
    private String numeroNotaFiscal;
    private String recibo;

    public Integer getIdDespesa() { return idDespesa; }
    public void setIdDespesa(Integer idDespesa) { this.idDespesa = idDespesa; }

    public Integer getIdAcademia() { return idAcademia; }
    public void setIdAcademia(Integer idAcademia) { this.idAcademia = idAcademia; }

    public Integer getIdBeneficiario() { return idBeneficiario; }
    public void setIdBeneficiario(Integer idBeneficiario) { this.idBeneficiario = idBeneficiario; }

    public Date getVencimento() { return vencimento; }
    public void setVencimento(Date vencimento) { this.vencimento = vencimento; }

    public BigDecimal getValorOriginal() { return valorOriginal; }
    public void setValorOriginal(BigDecimal valorOriginal) { this.valorOriginal = valorOriginal; }

    public String getNumeroNotaFiscal() { return numeroNotaFiscal; }
    public void setNumeroNotaFiscal(String numeroNotaFiscal) { this.numeroNotaFiscal = numeroNotaFiscal; }

    public String getRecibo() { return recibo; }
    public void setRecibo(String recibo) { this.recibo = recibo; }
}
