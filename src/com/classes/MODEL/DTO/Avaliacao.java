package com.classes.MODEL.DTO;

import java.sql.Date;
import java.sql.Timestamp;
import java.math.BigDecimal;

public class Avaliacao {
    private Integer idAvaliacao;
    private Integer idAcademia;
    private Integer idPessoa;
    private Integer idAvaliador;
    private Integer idResponsavelCadastro;
    private Date dataAvaliacao;
    private String praticaAtividadeFisica;
    private BigDecimal horasSono;
    private String qualidadeSono;
    private String aptidaoFisica;
    private String tabagismo;
    private String frequenciaAlcool;
    private Boolean usaMedicamento;
    private String medicamentos;
    private Boolean realizouCirurgia;
    private String cirurgias;
    private BigDecimal pesoKg;
    private BigDecimal alturaM;
    private BigDecimal imc;
    private BigDecimal gorduraPercentual;
    private BigDecimal massaMagraPercentual;
    private BigDecimal metabolismoBasalKcal;
    private Integer idadeMetabolica;
    private BigDecimal ombroCm;
    private BigDecimal peitoCm;
    private BigDecimal abdomenCm;
    private BigDecimal cinturaCm;
    private BigDecimal quadrilCm;
    private BigDecimal bicepsDireitoCm;
    private BigDecimal bicepsEsquerdoCm;
    private BigDecimal coxaDireitaCm;
    private BigDecimal coxaEsquerdaCm;

    public Integer getIdAvaliacao() { return idAvaliacao; }
    public void setIdAvaliacao(Integer idAvaliacao) { this.idAvaliacao = idAvaliacao; }

    public Integer getIdAcademia() { return idAcademia; }
    public void setIdAcademia(Integer idAcademia) { this.idAcademia = idAcademia; }

    public Integer getIdPessoa() { return idPessoa; }
    public void setIdPessoa(Integer idPessoa) { this.idPessoa = idPessoa; }

    public Integer getIdAvaliador() { return idAvaliador; }
    public void setIdAvaliador(Integer idAvaliador) { this.idAvaliador = idAvaliador; }

    public Integer getIdResponsavelCadastro() { return idResponsavelCadastro; }
    public void setIdResponsavelCadastro(Integer idResponsavelCadastro) { this.idResponsavelCadastro = idResponsavelCadastro; }

    public Date getDataAvaliacao() { return dataAvaliacao; }
    public void setDataAvaliacao(Date dataAvaliacao) { this.dataAvaliacao = dataAvaliacao; }

    public String getPraticaAtividadeFisica() { return praticaAtividadeFisica; }
    public void setPraticaAtividadeFisica(String praticaAtividadeFisica) { this.praticaAtividadeFisica = praticaAtividadeFisica; }

    public BigDecimal getHorasSono() { return horasSono; }
    public void setHorasSono(BigDecimal horasSono) { this.horasSono = horasSono; }

    public String getQualidadeSono() { return qualidadeSono; }
    public void setQualidadeSono(String qualidadeSono) { this.qualidadeSono = qualidadeSono; }

    public String getAptidaoFisica() { return aptidaoFisica; }
    public void setAptidaoFisica(String aptidaoFisica) { this.aptidaoFisica = aptidaoFisica; }

    public String getTabagismo() { return tabagismo; }
    public void setTabagismo(String tabagismo) { this.tabagismo = tabagismo; }

    public String getFrequenciaAlcool() { return frequenciaAlcool; }
    public void setFrequenciaAlcool(String frequenciaAlcool) { this.frequenciaAlcool = frequenciaAlcool; }

    public Boolean getUsaMedicamento() { return usaMedicamento; }
    public void setUsaMedicamento(Boolean usaMedicamento) { this.usaMedicamento = usaMedicamento; }

    public String getMedicamentos() { return medicamentos; }
    public void setMedicamentos(String medicamentos) { this.medicamentos = medicamentos; }

    public Boolean getRealizouCirurgia() { return realizouCirurgia; }
    public void setRealizouCirurgia(Boolean realizouCirurgia) { this.realizouCirurgia = realizouCirurgia; }

    public String getCirurgias() { return cirurgias; }
    public void setCirurgias(String cirurgias) { this.cirurgias = cirurgias; }

    public BigDecimal getPesoKg() { return pesoKg; }
    public void setPesoKg(BigDecimal pesoKg) { this.pesoKg = pesoKg; }

    public BigDecimal getAlturaM() { return alturaM; }
    public void setAlturaM(BigDecimal alturaM) { this.alturaM = alturaM; }

    public BigDecimal getImc() { return imc; }
    public void setImc(BigDecimal imc) { this.imc = imc; }

    public BigDecimal getGorduraPercentual() { return gorduraPercentual; }
    public void setGorduraPercentual(BigDecimal gorduraPercentual) { this.gorduraPercentual = gorduraPercentual; }

    public BigDecimal getMassaMagraPercentual() { return massaMagraPercentual; }
    public void setMassaMagraPercentual(BigDecimal massaMagraPercentual) { this.massaMagraPercentual = massaMagraPercentual; }

    public BigDecimal getMetabolismoBasalKcal() { return metabolismoBasalKcal; }
    public void setMetabolismoBasalKcal(BigDecimal metabolismoBasalKcal) { this.metabolismoBasalKcal = metabolismoBasalKcal; }

    public Integer getIdadeMetabolica() { return idadeMetabolica; }
    public void setIdadeMetabolica(Integer idadeMetabolica) { this.idadeMetabolica = idadeMetabolica; }

    public BigDecimal getOmbroCm() { return ombroCm; }
    public void setOmbroCm(BigDecimal ombroCm) { this.ombroCm = ombroCm; }

    public BigDecimal getPeitoCm() { return peitoCm; }
    public void setPeitoCm(BigDecimal peitoCm) { this.peitoCm = peitoCm; }

    public BigDecimal getAbdomenCm() { return abdomenCm; }
    public void setAbdomenCm(BigDecimal abdomenCm) { this.abdomenCm = abdomenCm; }

    public BigDecimal getCinturaCm() { return cinturaCm; }
    public void setCinturaCm(BigDecimal cinturaCm) { this.cinturaCm = cinturaCm; }

    public BigDecimal getQuadrilCm() { return quadrilCm; }
    public void setQuadrilCm(BigDecimal quadrilCm) { this.quadrilCm = quadrilCm; }

    public BigDecimal getBicepsDireitoCm() { return bicepsDireitoCm; }
    public void setBicepsDireitoCm(BigDecimal bicepsDireitoCm) { this.bicepsDireitoCm = bicepsDireitoCm; }

    public BigDecimal getBicepsEsquerdoCm() { return bicepsEsquerdoCm; }
    public void setBicepsEsquerdoCm(BigDecimal bicepsEsquerdoCm) { this.bicepsEsquerdoCm = bicepsEsquerdoCm; }

    public BigDecimal getCoxaDireitaCm() { return coxaDireitaCm; }
    public void setCoxaDireitaCm(BigDecimal coxaDireitaCm) { this.coxaDireitaCm = coxaDireitaCm; }

    public BigDecimal getCoxaEsquerdaCm() { return coxaEsquerdaCm; }
    public void setCoxaEsquerdaCm(BigDecimal coxaEsquerdaCm) { this.coxaEsquerdaCm = coxaEsquerdaCm; }
}
