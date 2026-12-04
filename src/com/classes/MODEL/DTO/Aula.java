package com.classes.MODEL.DTO;

import java.sql.Date;
import java.sql.Timestamp;
import java.math.BigDecimal;

public class Aula {
    private Integer idAula;
    private Integer idAcademia;
    private Timestamp inicio;
    private Integer duracaoMinutos;
    private Integer capacidade;
    private Integer vagasOcupadas;
    private Integer antecedenciaCancelamentoMinutos;

    public Integer getIdAula() { return idAula; }
    public void setIdAula(Integer idAula) { this.idAula = idAula; }

    public Integer getIdAcademia() { return idAcademia; }
    public void setIdAcademia(Integer idAcademia) { this.idAcademia = idAcademia; }

    public Timestamp getInicio() { return inicio; }
    public void setInicio(Timestamp inicio) { this.inicio = inicio; }

    public Integer getDuracaoMinutos() { return duracaoMinutos; }
    public void setDuracaoMinutos(Integer duracaoMinutos) { this.duracaoMinutos = duracaoMinutos; }

    public Integer getCapacidade() { return capacidade; }
    public void setCapacidade(Integer capacidade) { this.capacidade = capacidade; }

    public Integer getVagasOcupadas() { return vagasOcupadas; }
    public void setVagasOcupadas(Integer vagasOcupadas) { this.vagasOcupadas = vagasOcupadas; }

    public Integer getAntecedenciaCancelamentoMinutos() { return antecedenciaCancelamentoMinutos; }
    public void setAntecedenciaCancelamentoMinutos(Integer antecedenciaCancelamentoMinutos) { this.antecedenciaCancelamentoMinutos = antecedenciaCancelamentoMinutos; }
}
