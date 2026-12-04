package com.classes.MODEL.DTO;

import java.sql.Date;
import java.sql.Timestamp;
import java.math.BigDecimal;

public class Academia {
    private Integer idAcademia;
    private String nome;

    public Integer getIdAcademia() { return idAcademia; }
    public void setIdAcademia(Integer idAcademia) { this.idAcademia = idAcademia; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
}
