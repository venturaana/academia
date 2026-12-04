package com.classes.MODEL.DAO.MySQL;

import java.sql.*;
import com.classes.MODEL.DTO.Avaliacao;

public class AvaliacaoDAO implements IPersistencia<Avaliacao> {
    public boolean inserir(Connection conexao, Avaliacao registro) throws SQLException {
        String sql = "INSERT INTO AVALIACAO (ID_AVALIACAO, ID_ACADEMIA, ID_PESSOA, ID_AVALIADOR, ID_RESPONSAVEL_CADASTRO, DATA_AVALIACAO, PRATICA_ATIVIDADE_FISICA, HORAS_SONO, QUALIDADE_SONO, APTIDAO_FISICA, TABAGISMO, FREQUENCIA_ALCOOL, USA_MEDICAMENTO, MEDICAMENTOS, REALIZOU_CIRURGIA, CIRURGIAS, PESO_KG, ALTURA_M, GORDURA_PERCENTUAL, MASSA_MAGRA_PERCENTUAL, METABOLISMO_BASAL_KCAL, IDADE_METABOLICA, OMBRO_CM, PEITO_CM, ABDOMEN_CM, CINTURA_CM, QUADRIL_CM, BICEPS_DIREITO_CM, BICEPS_ESQUERDO_CM, COXA_DIREITA_CM, COXA_ESQUERDA_CM)"
                   + " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setObject(1, registro.getIdAvaliacao());
            comando.setObject(2, registro.getIdAcademia());
            comando.setObject(3, registro.getIdPessoa());
            comando.setObject(4, registro.getIdAvaliador());
            comando.setObject(5, registro.getIdResponsavelCadastro());
            comando.setObject(6, registro.getDataAvaliacao());
            comando.setObject(7, registro.getPraticaAtividadeFisica());
            comando.setObject(8, registro.getHorasSono());
            comando.setObject(9, registro.getQualidadeSono());
            comando.setObject(10, registro.getAptidaoFisica());
            comando.setObject(11, registro.getTabagismo());
            comando.setObject(12, registro.getFrequenciaAlcool());
            comando.setObject(13, registro.getUsaMedicamento());
            comando.setObject(14, registro.getMedicamentos());
            comando.setObject(15, registro.getRealizouCirurgia());
            comando.setObject(16, registro.getCirurgias());
            comando.setObject(17, registro.getPesoKg());
            comando.setObject(18, registro.getAlturaM());
            comando.setObject(19, registro.getGorduraPercentual());
            comando.setObject(20, registro.getMassaMagraPercentual());
            comando.setObject(21, registro.getMetabolismoBasalKcal());
            comando.setObject(22, registro.getIdadeMetabolica());
            comando.setObject(23, registro.getOmbroCm());
            comando.setObject(24, registro.getPeitoCm());
            comando.setObject(25, registro.getAbdomenCm());
            comando.setObject(26, registro.getCinturaCm());
            comando.setObject(27, registro.getQuadrilCm());
            comando.setObject(28, registro.getBicepsDireitoCm());
            comando.setObject(29, registro.getBicepsEsquerdoCm());
            comando.setObject(30, registro.getCoxaDireitaCm());
            comando.setObject(31, registro.getCoxaEsquerdaCm());
            return comando.executeUpdate() == 1;
        }
    }
}
