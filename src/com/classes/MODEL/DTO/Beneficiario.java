package com.classes.MODEL.DTO;

import java.sql.Date;
import java.sql.Timestamp;
import java.math.BigDecimal;

public class Beneficiario {
    private Integer idBeneficiario;
    private String nome;
    private String cnpj;

    public Integer getIdBeneficiario() { return idBeneficiario; }
    public void setIdBeneficiario(Integer idBeneficiario) { this.idBeneficiario = idBeneficiario; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }
}
