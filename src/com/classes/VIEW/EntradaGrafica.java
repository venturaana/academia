package com.classes.VIEW;

import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.function.Consumer;

import com.classes.MODEL.DTO.Endereco;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

final class EntradaGrafica extends Entrada {
    private static final String TITULO = "Academia";
    private static final List<Opcao> OPERACOES = List.of(
            new Opcao(1, "Meu cadastro"), new Opcao(2, "Aulas e vagas"),
            new Opcao(3, "Fazer check-in"), new Opcao(4, "Cancelar check-in"),
            new Opcao(5, "Histórico de avaliações"), new Opcao(6, "Cadastrar pessoa"),
            new Opcao(7, "Vincular pessoa existente"), new Opcao(8, "Cadastrar plano"),
            new Opcao(9, "Cadastrar aula"), new Opcao(10, "Cadastrar avaliação"),
            new Opcao(11, "Vender plano"), new Opcao(12, "Renovar contrato"),
            new Opcao(13, "Receber parcela"), new Opcao(14, "Autorizar recorrência"),
            new Opcao(15, "Cancelar recorrência"), new Opcao(16, "Cadastrar beneficiário"),
            new Opcao(17, "Registrar despesa"), new Opcao(18, "Dar baixa em despesa"),
            new Opcao(19, "Consultar relatório financeiro"), new Opcao(20, "Registrar nova atuação"),
            new Opcao(21, "Encerrar colaboração"), new Opcao(22, "Consultar contratos e parcelas"),
            new Opcao(23, "Vincular autorização a parcela"), new Opcao(24, "Atualizar minha profissão"),
            new Opcao(25, "Planos da unidade"), new Opcao(26, "Emitir renovação recorrente"),
            new Opcao(27, "Gerar relatórios com gráficos"));

    private record Opcao(int id, String texto) {
        @Override
        public String toString() {
            return texto;
        }
    }

    @Override
    public String lerString(String campo, boolean obrigatorio) {
        while (true) {
            String texto = dialogo(() -> JOptionPane.showInputDialog(null,
                    campo + (obrigatorio ? " (obrigatório)" : " (opcional)"), TITULO,
                    JOptionPane.QUESTION_MESSAGE));
            if (texto == null) throw new Cancelada();
            if (!texto.isBlank()) return texto.strip();
            if (!obrigatorio) return null;
            erro("Preencha o campo " + campo + ".");
        }
    }

    @Override
    List<Endereco> lerEnderecos(Formularios formularios) {
        return dialogo(() -> {
            List<Endereco> enderecos = new ArrayList<>();
            while (true) {
                String mensagem = "Endereços adicionados neste cadastro: " + enderecos.size() + ".";
                Object[] opcoes = {"Concluir cadastro", "Adicionar endereço", "Cancelar cadastro"};
                int escolha = JOptionPane.showOptionDialog(null, mensagem, TITULO, JOptionPane.DEFAULT_OPTION,
                        JOptionPane.QUESTION_MESSAGE, null, opcoes, opcoes[0]);
                if (escolha == 0) return enderecos;
                if (escolha != 1) throw new Cancelada();

                Endereco endereco = editarEndereco(enderecos.size() + 1);
                if (endereco != null) enderecos.add(endereco);
            }
        });
    }

    private Endereco editarEndereco(int numero) {
        Endereco endereco = new Endereco();
        List<CampoEndereco> campos = List.of(
                new CampoEndereco("CEP (ex. 89160-000)", 16, endereco::setCep),
                new CampoEndereco("Logradouro (rua, avenida ou estrada)", 180, endereco::setLogradouro),
                new CampoEndereco("Número do imóvel (ou s/n)", 15, endereco::setNumero),
                new CampoEndereco("Estado ou UF", 80, endereco::setEstado),
                new CampoEndereco("País", 80, endereco::setPais));
        JPanel painel = new JPanel(new GridLayout(0, 2, 8, 6));
        campos.forEach(campo -> adicionarCampo(painel, campo.rotulo(), campo.entrada()));
        Object[] opcoes = {"Adicionar", "Voltar"};
        while (JOptionPane.showOptionDialog(null,
                new Object[] {"Endereço " + numero + ". Preencha os campos que tiver disponíveis.", painel},
                TITULO, JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, opcoes, opcoes[0]) == 0) {
            try {
                campos.forEach(CampoEndereco::aplicar);
                return endereco;
            } catch (IllegalArgumentException erro) {
                JOptionPane.showMessageDialog(null, erro.getMessage(), TITULO, JOptionPane.ERROR_MESSAGE);
            }
        }
        return null;
    }

    private static void adicionarCampo(JPanel painel, String texto, JTextField campo) {
        JLabel rotulo = new JLabel(texto);
        rotulo.setLabelFor(campo);
        painel.add(rotulo);
        painel.add(campo);
    }

    private record CampoEndereco(String rotulo, int limite, Consumer<String> gravar, JTextField entrada) {
        CampoEndereco(String rotulo, int limite, Consumer<String> gravar) {
            this(rotulo, limite, gravar, new JTextField(22));
        }

        void aplicar() {
            String valor = entrada.getText().strip();
            if (valor.codePointCount(0, valor.length()) > limite) {
                throw new IllegalArgumentException("Use até " + limite + " caracteres em " + rotulo + ".");
            }
            gravar.accept(valor.isEmpty() ? null : valor);
        }
    }

    @Override
    Integer escolherUnidade(List<Map<String,Object>> unidades) {
        List<Opcao> opcoes = unidades.stream()
                .map(unidade -> new Opcao(((Number) unidade.get("ID_ACADEMIA")).intValue(),
                        unidade.get("NOME") + " — " + unidade.get("PERFIL")))
                .toList();
        if (opcoes.isEmpty()) {
            mostrar("Nenhuma unidade vinculada a esse CPF.");
            return null;
        }
        return escolher("Selecione sua unidade.", opcoes);
    }

    @Override
    Integer escolherOperacao(String perfil) {
        List<Opcao> opcoes = OPERACOES.stream().filter(opcao ->
                switch (opcao.id()) {
                    case 6, 7, 9, 10, 11, 12, 13, 14, 15, 23, 25, 26 -> "GESTOR".equals(perfil) || "COLABORADOR".equals(perfil);
                    case 8, 16, 17, 18, 19, 20, 21, 27 -> "GESTOR".equals(perfil);
                    default -> true;
                }).toList();
        return escolher("Perfil " + perfil + " • Escolha uma operação. Use Cancelar para voltar à unidade.",
                opcoes);
    }

    private Integer escolher(String mensagem, List<Opcao> opcoes) {
        Opcao escolha = (Opcao) dialogo(() -> JOptionPane.showInputDialog(null, mensagem, TITULO,
                JOptionPane.QUESTION_MESSAGE, null, opcoes.toArray(), opcoes.getFirst()));
        return escolha == null ? null : escolha.id();
    }

    @Override
    void mostrar(String mensagem) {
        dialogo(() -> {
            Object conteudo = mensagem;
            if (mensagem.length() > 80 || mensagem.contains("\n")) {
                JTextArea texto = new JTextArea(mensagem, Math.min(14, mensagem.split("\n").length + 2), 65);
                texto.setEditable(false);
                texto.setLineWrap(true);
                texto.setWrapStyleWord(true);
                texto.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
                texto.setCaretPosition(0);
                conteudo = new JScrollPane(texto);
            }
            JOptionPane.showMessageDialog(null, conteudo, TITULO, JOptionPane.INFORMATION_MESSAGE);
            return null;
        });
    }

    @Override
    void erro(String mensagem) {
        dialogo(() -> {
            JOptionPane.showMessageDialog(null, mensagem, TITULO, JOptionPane.ERROR_MESSAGE);
            return null;
        });
    }

    private static <T> T dialogo(Callable<T> mostrar) {
        FutureTask<T> tarefa = new FutureTask<>(mostrar);
        SwingUtilities.invokeLater(tarefa);
        try {
            return tarefa.get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new Cancelada();
        } catch (ExecutionException e) {
            if (e.getCause() instanceof Cancelada cancelada) throw cancelada;
            throw new IllegalStateException("Não foi possível abrir a interface gráfica.", e.getCause());
        }
    }
}
