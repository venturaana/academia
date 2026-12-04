package com.classes.MODEL.DTO;

import java.sql.Date;
import java.sql.Timestamp;
import java.math.BigDecimal;

public class CheckIn {
    private Integer idAula;
    private Integer idAcademia;
    private Integer idPessoa;
    private Integer idContrato;
    private Integer idPeriodo;
    private Timestamp registradoEm;
    private Timestamp canceladoEm;

    public Integer getIdAula() { return idAula; }
    public void setIdAula(Integer idAula) { this.idAula = idAula; }

    public Integer getIdAcademia() { return idAcademia; }
    public void setIdAcademia(Integer idAcademia) { this.idAcademia = idAcademia; }

    public Integer getIdPessoa() { return idPessoa; }
    public void setIdPessoa(Integer idPessoa) { this.idPessoa = idPessoa; }

    public Integer getIdContrato() { return idContrato; }
    public void setIdContrato(Integer idContrato) { this.idContrato = idContrato; }

    public Integer getIdPeriodo() { return idPeriodo; }
    public void setIdPeriodo(Integer idPeriodo) { this.idPeriodo = idPeriodo; }

    public Timestamp getRegistradoEm() { return registradoEm; }
    public void setRegistradoEm(Timestamp registradoEm) { this.registradoEm = registradoEm; }

    public Timestamp getCanceladoEm() { return canceladoEm; }
    public void setCanceladoEm(Timestamp canceladoEm) { this.canceladoEm = canceladoEm; }
}
