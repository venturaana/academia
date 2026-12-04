package com.classes.MODEL.DTO;

import java.sql.Date;
import java.sql.Timestamp;
import java.math.BigDecimal;

public class Vinculo {
    private Integer idAcademia;
    private Integer idPessoa;

    public Integer getIdAcademia() { return idAcademia; }
    public void setIdAcademia(Integer idAcademia) { this.idAcademia = idAcademia; }

    public Integer getIdPessoa() { return idPessoa; }
    public void setIdPessoa(Integer idPessoa) { this.idPessoa = idPessoa; }
}
