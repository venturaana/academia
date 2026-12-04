package com.classes.VIEW;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import com.classes.MODEL.DTO.Endereco;
import java.sql.Date;
import java.sql.Timestamp;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
public class Entrada {
    private static final DateTimeFormatter DATA_BRASILEIRA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private final Scanner teclado = new Scanner(System.in);
    public String lerString(String campo, boolean obrigatorio) {
        System.out.print(campo + (obrigatorio ? ": " : " (opcional): "));
        String texto = teclado.nextLine().trim();
        while (texto.isEmpty() && obrigatorio) {
            erro("Preencha o campo " + campo + ".");
            System.out.print(campo + ": ");
            texto = teclado.nextLine().trim();
        }
        return texto.isEmpty() ? null : texto;
    }
    void mostrar(String mensagem) {
        System.out.println(mensagem);
    }

    void erro(String mensagem) {
        System.err.println(mensagem);
    }

    Integer escolherUnidade(java.util.List<java.util.Map<String,Object>> unidades) {
        unidades.forEach(System.out::println);
        return lerInteger("Unidade (0 para sair)", true);
    }

    Integer escolherOperacao(String perfil) {
        mostrar("Perfil: " + perfil);
        mostrar("1 Meu cadastro | 2 Aulas e vagas | 3 Check-in | 4 Cancelar check-in | 5 Histórico de avaliações");
        mostrar("6 Cadastrar pessoa | 7 Vincular pessoa existente | 8 Plano | 9 Aula | 10 Avaliação");
        mostrar("11 Vender plano | 12 Renovar | 13 Receber parcela | 14 Autorizar recorrência | 15 Cancelar recorrência");
        mostrar("16 Beneficiário | 17 Despesa | 18 Baixa de despesa | 19 Relatórios | 20 Nova atuação | 21 Encerrar colaboração | 22 Consultar contratos e parcelas");
        mostrar("23 Vincular autorização a uma parcela | 24 Atualizar minha profissão | 25 Planos da unidade | 26 Emitir renovação recorrente | 27 Gerar gráficos");
        return lerInteger("Operação", true);
    }

    List<Endereco> lerEnderecos(Formularios formularios) {
        int quantidade = formularios.lerQuantidadeEnderecos();
        List<Endereco> enderecos = new ArrayList<>();
        for (int i = 0; i < quantidade; i++) {
            mostrar("Endereço " + (i + 1) + " de " + quantidade
                    + ". Preencha CEP, logradouro, número, estado e país quando disponíveis.");
            enderecos.add(formularios.lerEndereco());
        }
        return enderecos;
    }

    static final class Cancelada extends RuntimeException {
    }

    public Integer lerInteger(String c, boolean o) {
        String s = lerString(c,o); return s == null ? null : Integer.valueOf(s);
    }
    public BigDecimal lerBigDecimal(String c, boolean o) {
        String s = lerString(c,o); return s == null ? null : new BigDecimal(s.replace(',', '.'));
    }
    public Date lerDate(String campo, boolean obrigatorio) {
        while (true) {
            String texto = lerString(campo + " (DD/MM/AAAA ou AAAA-MM-DD)", obrigatorio);
            if (texto == null) return null;
            try {
                LocalDate data = texto.contains("/")
                        ? LocalDate.parse(texto, DATA_BRASILEIRA)
                        : LocalDate.parse(texto);
                return Date.valueOf(data);
            } catch (DateTimeParseException e) {
                erro("Data inválida. Use DD/MM/AAAA ou AAAA-MM-DD.");
            }
        }
    }
    public Timestamp lerTimestamp(String c, boolean o) {
        String s = lerString(c+" (AAAA-MM-DD HH:MM)",o); return s == null ? null : Timestamp.valueOf(java.time.LocalDateTime.parse(s.replace(' ','T')));
    }
    public Boolean lerBoolean(String c, boolean o) {
        String s = lerString(c+" (S/N)",o);
        if (s == null) return null;
        if ("S".equalsIgnoreCase(s)) return true;
        if ("N".equalsIgnoreCase(s)) return false;
        throw new IllegalArgumentException("Use S ou N.");
    }
}
