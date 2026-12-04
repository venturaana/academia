package com.classes.VIEW;

import java.util.*;
import com.classes.MODEL.DTO.*;

public class Formularios {
    private final Entrada entrada;
    public Formularios(Entrada entrada) { this.entrada = entrada; }

    public Academia lerAcademia(String... definidos) {
        List<String> fixos = Arrays.asList(definidos);
        Academia registro = new Academia();
        if (!fixos.contains("ID_ACADEMIA")) registro.setIdAcademia(entrada.lerInteger("ID_ACADEMIA ".trim(), true));
        if (!fixos.contains("NOME")) registro.setNome(entrada.lerString("NOME ".trim(), true));
        return registro;
    }

    public Pessoa lerPessoa(String... definidos) {
        List<String> fixos = Arrays.asList(definidos);
        Pessoa registro = new Pessoa();
        if (!fixos.contains("ID_PESSOA")) registro.setIdPessoa(lerIdPessoa());
        if (!fixos.contains("NOME")) registro.setNome(texto("Nome", true, 100));
        if (!fixos.contains("SOBRENOME")) registro.setSobrenome(texto("Sobrenome", true, 150));
        if (!fixos.contains("CPF")) registro.setCpf(lerCpf());
        if (!fixos.contains("EMAIL")) registro.setEmail(lerEmail());
        if (!fixos.contains("NACIONALIDADE")) registro.setNacionalidade(texto("Nacionalidade", false, 80));
        if (!fixos.contains("DATA_NASCIMENTO")) registro.setDataNascimento(lerNascimento());
        if (!fixos.contains("TELEFONE")) registro.setTelefone(texto("Telefone com DDD", false, 25));
        if (!fixos.contains("PROFISSAO")) registro.setProfissao(texto("Profissão", false, 120));
        if (!fixos.contains("GENERO")) registro.setGenero(texto("Gênero", false, 60));
        return registro;
    }

    public Endereco lerEndereco() {
        Endereco registro = new Endereco();
        registro.setCep(texto("CEP (ex. 89160-000)", false, 16));
        registro.setLogradouro(texto("Logradouro (rua, avenida ou estrada)", false, 180));
        registro.setNumero(texto("Número do imóvel (ou s/n)", false, 15));
        registro.setEstado(texto("Estado ou UF (ex. Santa Catarina ou SC)", false, 80));
        registro.setPais(texto("País (ex. Brasil)", false, 80));
        return registro;
    }

    int lerIdPessoa() {
        return lerInteiroMinimo("ID da pessoa", 1);
    }

    int lerQuantidadeEnderecos() {
        return lerInteiroMinimo("Quantidade de endereços (0 para nenhum)", 0);
    }

    private int lerInteiroMinimo(String campo, int minimo) {
        while (true) {
            try {
                int valor = entrada.lerInteger(campo, true);
                if (valor >= minimo) return valor;
            } catch (NumberFormatException e) {
                // A mesma pergunta será exibida abaixo.
            }
            entrada.erro("Informe um número inteiro maior ou igual a " + minimo + ".");
        }
    }

    String lerCpf() {
        while (true) {
            String cpf = entrada.lerString("CPF (11 dígitos, com ou sem pontuação)", true);
            if (cpf.matches("[0-9]{11}|[0-9]{3}\\.[0-9]{3}\\.[0-9]{3}-[0-9]{2}")) return cpf;
            entrada.erro("Informe um CPF com 11 dígitos, com ou sem pontuação.");
        }
    }

    private String lerEmail() {
        while (true) {
            String email = texto("E-mail", false, 254);
            if (email == null || email.matches("[^\\s@]+@[^\\s@]+")) return email;
            entrada.erro("Informe um e-mail no formato nome@domínio ou deixe o campo em branco.");
        }
    }

    private java.sql.Date lerNascimento() {
        while (true) {
            java.sql.Date data = entrada.lerDate("Data de nascimento", true);
            if (!data.toLocalDate().isAfter(java.time.LocalDate.now()) && data.toLocalDate().getYear() >= 1000) {
                return data;
            }
            entrada.erro("Informe uma data de nascimento válida, até o dia de hoje.");
        }
    }

    private String texto(String campo, boolean obrigatorio, int limite) {
        while (true) {
            String valor = entrada.lerString(campo, obrigatorio);
            if (valor == null || valor.codePointCount(0, valor.length()) <= limite) return valor;
            entrada.erro("Use até " + limite + " caracteres em " + campo + ".");
        }
    }

    public Vinculo lerVinculo(String... definidos) {
        List<String> fixos = Arrays.asList(definidos);
        Vinculo registro = new Vinculo();
        if (!fixos.contains("ID_ACADEMIA")) registro.setIdAcademia(entrada.lerInteger("ID_ACADEMIA ".trim(), true));
        if (!fixos.contains("ID_PESSOA")) registro.setIdPessoa(entrada.lerInteger("ID_PESSOA ".trim(), true));
        return registro;
    }

    public Atuacao lerAtuacao(String... definidos) {
        List<String> fixos = Arrays.asList(definidos);
        Atuacao registro = new Atuacao();
        if (!fixos.contains("ID_ATUACAO")) registro.setIdAtuacao(entrada.lerInteger("ID_ATUACAO ".trim(), true));
        if (!fixos.contains("ID_ACADEMIA")) registro.setIdAcademia(entrada.lerInteger("ID_ACADEMIA ".trim(), true));
        if (!fixos.contains("ID_PESSOA")) registro.setIdPessoa(entrada.lerInteger("ID_PESSOA ".trim(), true));
        if (!fixos.contains("FUNCAO")) registro.setFuncao(entrada.lerString("FUNCAO GESTOR,COLABORADOR".trim(), true));
        if (!fixos.contains("DATA_INICIO")) registro.setDataInicio(entrada.lerDate("DATA_INICIO ".trim(), true));
        if (!fixos.contains("DATA_FIM")) registro.setDataFim(entrada.lerDate("DATA_FIM ".trim(), false));
        return registro;
    }

    public Plano lerPlano(String... definidos) {
        List<String> fixos = Arrays.asList(definidos);
        Plano registro = new Plano();
        if (!fixos.contains("ID_PLANO")) registro.setIdPlano(entrada.lerInteger("ID_PLANO ".trim(), true));
        if (!fixos.contains("ID_ACADEMIA")) registro.setIdAcademia(entrada.lerInteger("ID_ACADEMIA ".trim(), true));
        if (!fixos.contains("NOME")) registro.setNome(entrada.lerString("NOME ".trim(), true));
        if (!fixos.contains("DURACAO_MESES")) registro.setDuracaoMeses(entrada.lerInteger("DURACAO_MESES ".trim(), true));
        return registro;
    }

    public Contrato lerContrato(String... definidos) {
        List<String> fixos = Arrays.asList(definidos);
        Contrato registro = new Contrato();
        if (!fixos.contains("ID_CONTRATO")) registro.setIdContrato(entrada.lerInteger("ID_CONTRATO ".trim(), true));
        if (!fixos.contains("ID_ACADEMIA")) registro.setIdAcademia(entrada.lerInteger("ID_ACADEMIA ".trim(), true));
        if (!fixos.contains("ID_PESSOA")) registro.setIdPessoa(entrada.lerInteger("ID_PESSOA ".trim(), true));
        if (!fixos.contains("ID_PLANO")) registro.setIdPlano(entrada.lerInteger("ID_PLANO ".trim(), true));
        if (!fixos.contains("DATA_CONTRATACAO")) registro.setDataContratacao(entrada.lerDate("DATA_CONTRATACAO ".trim(), true));
        return registro;
    }

    public PeriodoContrato lerPeriodoContrato(String... definidos) {
        List<String> fixos = Arrays.asList(definidos);
        PeriodoContrato registro = new PeriodoContrato();
        if (!fixos.contains("ID_PERIODO")) registro.setIdPeriodo(entrada.lerInteger("ID_PERIODO ".trim(), true));
        if (!fixos.contains("ID_CONTRATO")) registro.setIdContrato(entrada.lerInteger("ID_CONTRATO ".trim(), true));
        if (!fixos.contains("NUMERO_PERIODO")) registro.setNumeroPeriodo(entrada.lerInteger("NUMERO_PERIODO ".trim(), true));
        if (!fixos.contains("DATA_INICIO")) registro.setDataInicio(entrada.lerDate("DATA_INICIO ".trim(), true));
        if (!fixos.contains("DURACAO_MESES")) registro.setDuracaoMeses(entrada.lerInteger("DURACAO_MESES ".trim(), true));
        if (!fixos.contains("VALOR_ACORDADO")) registro.setValorAcordado(entrada.lerBigDecimal("VALOR_ACORDADO ".trim(), true));
        if (!fixos.contains("ATIVO")) registro.setAtivo(entrada.lerBoolean("ATIVO ".trim(), true));
        return registro;
    }

    public AutorizacaoRecorrencia lerAutorizacaoRecorrencia(String... definidos) {
        List<String> fixos = Arrays.asList(definidos);
        AutorizacaoRecorrencia registro = new AutorizacaoRecorrencia();
        if (!fixos.contains("ID_AUTORIZACAO")) registro.setIdAutorizacao(entrada.lerInteger("ID_AUTORIZACAO ".trim(), true));
        if (!fixos.contains("ID_CONTRATO")) registro.setIdContrato(entrada.lerInteger("ID_CONTRATO ".trim(), true));
        if (!fixos.contains("VALOR")) registro.setValor(entrada.lerBigDecimal("VALOR ".trim(), true));
        if (!fixos.contains("PERIODICIDADE_DIAS")) registro.setPeriodicidadeDias(entrada.lerInteger("PERIODICIDADE_DIAS ".trim(), false));
        if (!fixos.contains("PERIODICIDADE_MESES")) registro.setPeriodicidadeMeses(entrada.lerInteger("PERIODICIDADE_MESES ".trim(), false));
        if (!fixos.contains("DATA_INICIO")) registro.setDataInicio(entrada.lerDate("DATA_INICIO ".trim(), true));
        if (!fixos.contains("DATA_FIM")) registro.setDataFim(entrada.lerDate("DATA_FIM ".trim(), false));
        if (!fixos.contains("DATA_CANCELAMENTO")) registro.setDataCancelamento(entrada.lerDate("DATA_CANCELAMENTO ".trim(), false));
        return registro;
    }

    public Cobranca lerCobranca(String... definidos) {
        List<String> fixos = Arrays.asList(definidos);
        Cobranca registro = new Cobranca();
        if (!fixos.contains("ID_COBRANCA")) registro.setIdCobranca(entrada.lerInteger("ID_COBRANCA ".trim(), true));
        if (!fixos.contains("ID_CONTRATO")) registro.setIdContrato(entrada.lerInteger("ID_CONTRATO ".trim(), true));
        if (!fixos.contains("ID_PERIODO")) registro.setIdPeriodo(entrada.lerInteger("ID_PERIODO ".trim(), true));
        if (!fixos.contains("ID_AUTORIZACAO")) registro.setIdAutorizacao(entrada.lerInteger("ID_AUTORIZACAO ".trim(), false));
        if (!fixos.contains("NUMERO_PARCELA")) registro.setNumeroParcela(entrada.lerInteger("NUMERO_PARCELA ".trim(), true));
        if (!fixos.contains("VENCIMENTO")) registro.setVencimento(entrada.lerDate("VENCIMENTO ".trim(), true));
        if (!fixos.contains("VALOR")) registro.setValor(entrada.lerBigDecimal("VALOR ".trim(), true));
        return registro;
    }

    public Pagamento lerPagamento(String... definidos) {
        List<String> fixos = Arrays.asList(definidos);
        Pagamento registro = new Pagamento();
        if (!fixos.contains("ID_COBRANCA")) registro.setIdCobranca(entrada.lerInteger("ID_COBRANCA ".trim(), true));
        if (!fixos.contains("DATA_PAGAMENTO")) registro.setDataPagamento(entrada.lerDate("DATA_PAGAMENTO ".trim(), true));
        if (!fixos.contains("FORMA")) registro.setForma(entrada.lerString("FORMA DINHEIRO,PIX,CREDITO_A_VISTA,CREDITO_PARCELADO,CREDITO_RECORRENTE".trim(), true));
        if (!fixos.contains("QUANTIDADE_PARCELAS")) registro.setQuantidadeParcelas(entrada.lerInteger("QUANTIDADE_PARCELAS ".trim(), false));
        return registro;
    }

    public Avaliacao lerAvaliacao(String... definidos) {
        List<String> fixos = Arrays.asList(definidos);
        Avaliacao registro = new Avaliacao();
        if (!fixos.contains("ID_AVALIACAO")) registro.setIdAvaliacao(entrada.lerInteger("ID_AVALIACAO ".trim(), true));
        if (!fixos.contains("ID_ACADEMIA")) registro.setIdAcademia(entrada.lerInteger("ID_ACADEMIA ".trim(), true));
        if (!fixos.contains("ID_PESSOA")) registro.setIdPessoa(entrada.lerInteger("ID_PESSOA ".trim(), true));
        if (!fixos.contains("ID_AVALIADOR")) registro.setIdAvaliador(entrada.lerInteger("ID_AVALIADOR ".trim(), true));
        if (!fixos.contains("ID_RESPONSAVEL_CADASTRO")) registro.setIdResponsavelCadastro(entrada.lerInteger("ID_RESPONSAVEL_CADASTRO ".trim(), true));
        if (!fixos.contains("DATA_AVALIACAO")) registro.setDataAvaliacao(entrada.lerDate("DATA_AVALIACAO ".trim(), true));
        if (!fixos.contains("PRATICA_ATIVIDADE_FISICA")) registro.setPraticaAtividadeFisica(entrada.lerString("PRATICA_ATIVIDADE_FISICA ".trim(), false));
        if (!fixos.contains("HORAS_SONO")) registro.setHorasSono(entrada.lerBigDecimal("HORAS_SONO ".trim(), false));
        if (!fixos.contains("QUALIDADE_SONO")) registro.setQualidadeSono(entrada.lerString("QUALIDADE_SONO ".trim(), false));
        if (!fixos.contains("APTIDAO_FISICA")) registro.setAptidaoFisica(entrada.lerString("APTIDAO_FISICA ".trim(), false));
        if (!fixos.contains("TABAGISMO")) registro.setTabagismo(entrada.lerString("TABAGISMO ".trim(), false));
        if (!fixos.contains("FREQUENCIA_ALCOOL")) registro.setFrequenciaAlcool(entrada.lerString("FREQUENCIA_ALCOOL ".trim(), false));
        if (!fixos.contains("USA_MEDICAMENTO")) registro.setUsaMedicamento(entrada.lerBoolean("USA_MEDICAMENTO ".trim(), true));
        if (!fixos.contains("MEDICAMENTOS")) registro.setMedicamentos(entrada.lerString("MEDICAMENTOS ".trim(), false));
        if (!fixos.contains("REALIZOU_CIRURGIA")) registro.setRealizouCirurgia(entrada.lerBoolean("REALIZOU_CIRURGIA ".trim(), true));
        if (!fixos.contains("CIRURGIAS")) registro.setCirurgias(entrada.lerString("CIRURGIAS ".trim(), false));
        if (!fixos.contains("PESO_KG")) registro.setPesoKg(entrada.lerBigDecimal("PESO_KG ".trim(), false));
        if (!fixos.contains("ALTURA_M")) registro.setAlturaM(entrada.lerBigDecimal("ALTURA_M ".trim(), false));
        if (!fixos.contains("GORDURA_PERCENTUAL")) registro.setGorduraPercentual(entrada.lerBigDecimal("GORDURA_PERCENTUAL ".trim(), false));
        if (!fixos.contains("MASSA_MAGRA_PERCENTUAL")) registro.setMassaMagraPercentual(entrada.lerBigDecimal("MASSA_MAGRA_PERCENTUAL ".trim(), false));
        if (!fixos.contains("METABOLISMO_BASAL_KCAL")) registro.setMetabolismoBasalKcal(entrada.lerBigDecimal("METABOLISMO_BASAL_KCAL ".trim(), false));
        if (!fixos.contains("IDADE_METABOLICA")) registro.setIdadeMetabolica(entrada.lerInteger("IDADE_METABOLICA ".trim(), false));
        if (!fixos.contains("OMBRO_CM")) registro.setOmbroCm(entrada.lerBigDecimal("OMBRO_CM ".trim(), false));
        if (!fixos.contains("PEITO_CM")) registro.setPeitoCm(entrada.lerBigDecimal("PEITO_CM ".trim(), false));
        if (!fixos.contains("ABDOMEN_CM")) registro.setAbdomenCm(entrada.lerBigDecimal("ABDOMEN_CM ".trim(), false));
        if (!fixos.contains("CINTURA_CM")) registro.setCinturaCm(entrada.lerBigDecimal("CINTURA_CM ".trim(), false));
        if (!fixos.contains("QUADRIL_CM")) registro.setQuadrilCm(entrada.lerBigDecimal("QUADRIL_CM ".trim(), false));
        if (!fixos.contains("BICEPS_DIREITO_CM")) registro.setBicepsDireitoCm(entrada.lerBigDecimal("BICEPS_DIREITO_CM ".trim(), false));
        if (!fixos.contains("BICEPS_ESQUERDO_CM")) registro.setBicepsEsquerdoCm(entrada.lerBigDecimal("BICEPS_ESQUERDO_CM ".trim(), false));
        if (!fixos.contains("COXA_DIREITA_CM")) registro.setCoxaDireitaCm(entrada.lerBigDecimal("COXA_DIREITA_CM ".trim(), false));
        if (!fixos.contains("COXA_ESQUERDA_CM")) registro.setCoxaEsquerdaCm(entrada.lerBigDecimal("COXA_ESQUERDA_CM ".trim(), false));
        return registro;
    }

    public OcorrenciaSaude lerOcorrenciaSaude(String... definidos) {
        List<String> fixos = Arrays.asList(definidos);
        OcorrenciaSaude registro = new OcorrenciaSaude();
        if (!fixos.contains("ID_OCORRENCIA")) registro.setIdOcorrencia(entrada.lerInteger("ID_OCORRENCIA ".trim(), true));
        if (!fixos.contains("ID_AVALIACAO")) registro.setIdAvaliacao(entrada.lerInteger("ID_AVALIACAO ".trim(), true));
        if (!fixos.contains("ORIGEM")) registro.setOrigem(entrada.lerString("ORIGEM PESSOAL,FAMILIAR".trim(), true));
        if (!fixos.contains("DESCRICAO")) registro.setDescricao(entrada.lerString("DESCRICAO ".trim(), true));
        return registro;
    }

    public Aula lerAula(String... definidos) {
        List<String> fixos = Arrays.asList(definidos);
        Aula registro = new Aula();
        if (!fixos.contains("ID_AULA")) registro.setIdAula(entrada.lerInteger("ID_AULA ".trim(), true));
        if (!fixos.contains("ID_ACADEMIA")) registro.setIdAcademia(entrada.lerInteger("ID_ACADEMIA ".trim(), true));
        if (!fixos.contains("INICIO")) registro.setInicio(entrada.lerTimestamp("INICIO ".trim(), true));
        if (!fixos.contains("DURACAO_MINUTOS")) registro.setDuracaoMinutos(entrada.lerInteger("DURACAO_MINUTOS ".trim(), true));
        if (!fixos.contains("CAPACIDADE")) registro.setCapacidade(entrada.lerInteger("CAPACIDADE ".trim(), true));
        if (!fixos.contains("ANTECEDENCIA_CANCELAMENTO_MINUTOS")) registro.setAntecedenciaCancelamentoMinutos(entrada.lerInteger("ANTECEDENCIA_CANCELAMENTO_MINUTOS ".trim(), true));
        return registro;
    }

    public CheckIn lerCheckIn(String... definidos) {
        List<String> fixos = Arrays.asList(definidos);
        CheckIn registro = new CheckIn();
        if (!fixos.contains("ID_AULA")) registro.setIdAula(entrada.lerInteger("ID_AULA ".trim(), true));
        if (!fixos.contains("ID_ACADEMIA")) registro.setIdAcademia(entrada.lerInteger("ID_ACADEMIA ".trim(), true));
        if (!fixos.contains("ID_PESSOA")) registro.setIdPessoa(entrada.lerInteger("ID_PESSOA ".trim(), true));
        if (!fixos.contains("ID_CONTRATO")) registro.setIdContrato(entrada.lerInteger("ID_CONTRATO ".trim(), true));
        if (!fixos.contains("ID_PERIODO")) registro.setIdPeriodo(entrada.lerInteger("ID_PERIODO ".trim(), true));
        return registro;
    }

    public Beneficiario lerBeneficiario(String... definidos) {
        List<String> fixos = Arrays.asList(definidos);
        Beneficiario registro = new Beneficiario();
        if (!fixos.contains("ID_BENEFICIARIO")) registro.setIdBeneficiario(entrada.lerInteger("ID_BENEFICIARIO ".trim(), true));
        if (!fixos.contains("NOME")) registro.setNome(entrada.lerString("NOME ".trim(), true));
        if (!fixos.contains("CNPJ")) registro.setCnpj(entrada.lerString("CNPJ ".trim(), true));
        return registro;
    }

    public Despesa lerDespesa(String... definidos) {
        List<String> fixos = Arrays.asList(definidos);
        Despesa registro = new Despesa();
        if (!fixos.contains("ID_DESPESA")) registro.setIdDespesa(entrada.lerInteger("ID_DESPESA ".trim(), true));
        if (!fixos.contains("ID_ACADEMIA")) registro.setIdAcademia(entrada.lerInteger("ID_ACADEMIA ".trim(), true));
        if (!fixos.contains("ID_BENEFICIARIO")) registro.setIdBeneficiario(entrada.lerInteger("ID_BENEFICIARIO ".trim(), true));
        if (!fixos.contains("VENCIMENTO")) registro.setVencimento(entrada.lerDate("VENCIMENTO ".trim(), true));
        if (!fixos.contains("VALOR_ORIGINAL")) registro.setValorOriginal(entrada.lerBigDecimal("VALOR_ORIGINAL ".trim(), true));
        if (!fixos.contains("NUMERO_NOTA_FISCAL")) registro.setNumeroNotaFiscal(entrada.lerString("NUMERO_NOTA_FISCAL ".trim(), false));
        if (!fixos.contains("RECIBO")) registro.setRecibo(entrada.lerString("RECIBO ".trim(), false));
        return registro;
    }

    public BaixaDespesa lerBaixaDespesa(String... definidos) {
        List<String> fixos = Arrays.asList(definidos);
        BaixaDespesa registro = new BaixaDespesa();
        if (!fixos.contains("ID_DESPESA")) registro.setIdDespesa(entrada.lerInteger("ID_DESPESA ".trim(), true));
        if (!fixos.contains("ID_ACADEMIA")) registro.setIdAcademia(entrada.lerInteger("ID_ACADEMIA ".trim(), true));
        if (!fixos.contains("ID_GESTOR")) registro.setIdGestor(entrada.lerInteger("ID_GESTOR ".trim(), true));
        if (!fixos.contains("DATA_PAGAMENTO")) registro.setDataPagamento(entrada.lerDate("DATA_PAGAMENTO ".trim(), true));
        if (!fixos.contains("VALOR_PAGO")) registro.setValorPago(entrada.lerBigDecimal("VALOR_PAGO ".trim(), true));
        if (!fixos.contains("FORMA")) registro.setForma(entrada.lerString("FORMA BOLETO,PIX,CARTAO".trim(), true));
        return registro;
    }
}
