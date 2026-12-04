package com.classes.VIEW;

import com.classes.Conexao.Conexao;
import java.awt.Desktop;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.*;

public class RelatoriosAcademia {
    public static void main(String[] args) throws SQLException, IOException {
        try (Connection conexao = Conexao.conectar()) {
            gerar(conexao);
        }
    }

    public static void gerar(Connection conexao) throws SQLException, IOException {
        Path arquivo = gerarArquivo(conexao, null);
        System.out.println("Relatórios gerados em " + arquivo);
        abrir(arquivo);
    }

    static Path gerarArquivo(Connection con, Integer academia) throws SQLException, IOException {
        StringBuilder graficos = new StringBuilder();
        StringBuilder individuais = new StringBuilder();
        try (PreparedStatement ps = con.prepareStatement("""
            SELECT DISTINCT A.ID_PESSOA, A.ID_ACADEMIA, P.NOME, P.SOBRENOME
            FROM AVALIACAO A JOIN PESSOA P ON P.ID_PESSOA=A.ID_PESSOA
            WHERE A.ID_ACADEMIA=COALESCE(?, A.ID_ACADEMIA)
            ORDER BY P.NOME, P.SOBRENOME, A.ID_PESSOA, A.ID_ACADEMIA
            """)) {
            ps.setObject(1, academia, Types.INTEGER);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int pessoa = rs.getInt(1), unidade = rs.getInt(2);
                    String id = "peso" + pessoa + "_" + unidade;
                    individuais.append("<div class=\"grafico\" id=\"").append(id).append("\"></div>");
                    grafico(graficos, con, unidade, id,
                        rs.getString(3) + " " + rs.getString(4) + " — Unidade " + unidade,
                        "LineChart", "kg", """
                        SELECT DATE_FORMAT(DATA_AVALIACAO, '%d/%m/%Y'), PESO_KG
                        FROM AVALIACAO WHERE ID_ACADEMIA=? AND ID_PESSOA=?
                        ORDER BY DATA_AVALIACAO
                        """, pessoa, "Data", "Peso (kg)");
                }
            }
        }
        if (individuais.length()==0) individuais.append("Nenhuma avaliação encontrada nesta unidade.");
        // Relatório 2: primeira e última avaliação na mesma unidade.
        grafico(graficos, con, academia, "composicao", "Evolução da composição corporal", "ColumnChart", "kg", """
            SELECT CONCAT(P.NOME, ' ', P.SOBRENOME, ' — ', AC.NOME),
                ROUND(AF.PESO_KG - AI.PESO_KG, 2),
                ROUND((AF.PESO_KG * AF.GORDURA_PERCENTUAL - AI.PESO_KG * AI.GORDURA_PERCENTUAL)/100, 2),
                ROUND((AF.PESO_KG * AF.MASSA_MAGRA_PERCENTUAL - AI.PESO_KG * AI.MASSA_MAGRA_PERCENTUAL)/100, 2)
            FROM AVALIACAO AI
            JOIN AVALIACAO AF ON AF.ID_PESSOA=AI.ID_PESSOA AND AF.ID_ACADEMIA=AI.ID_ACADEMIA
            JOIN PESSOA P ON P.ID_PESSOA=AI.ID_PESSOA
            JOIN ACADEMIA AC ON AC.ID_ACADEMIA=AI.ID_ACADEMIA
            WHERE AI.ID_ACADEMIA = COALESCE(?, AI.ID_ACADEMIA)
              AND AI.DATA_AVALIACAO=(SELECT MIN(X.DATA_AVALIACAO) FROM AVALIACAO X WHERE X.ID_PESSOA=AI.ID_PESSOA AND X.ID_ACADEMIA=AI.ID_ACADEMIA)
              AND AF.DATA_AVALIACAO=(SELECT MAX(X.DATA_AVALIACAO) FROM AVALIACAO X WHERE X.ID_PESSOA=AF.ID_PESSOA AND X.ID_ACADEMIA=AF.ID_ACADEMIA)
              AND AF.DATA_AVALIACAO>AI.DATA_AVALIACAO
            ORDER BY P.NOME, AC.NOME
            """, "Aluno / unidade", "Peso", "Gordura", "Massa magra");
        // Relatório 3: última avaliação de cada aluno ativo adulto, por unidade.
        grafico(graficos, con, academia, "imc", "Classificação do IMC por unidade", "ColumnChart", "Alunos", """
            SELECT CONCAT(AC.NOME, ' — ', CASE WHEN A.IMC<18.5 THEN 'Abaixo do peso'
                WHEN A.IMC<25 THEN 'Peso normal' WHEN A.IMC<30 THEN 'Sobrepeso'
                WHEN A.IMC<35 THEN 'Obesidade I' WHEN A.IMC<40 THEN 'Obesidade II' ELSE 'Obesidade III' END) AS CLASSIFICACAO,
                COUNT(*)
            FROM AVALIACAO A JOIN ACADEMIA AC ON AC.ID_ACADEMIA=A.ID_ACADEMIA
            JOIN PESSOA P ON P.ID_PESSOA=A.ID_PESSOA
            JOIN VW_PERFIL_EFETIVO V ON V.ID_PESSOA=A.ID_PESSOA AND V.ID_ACADEMIA=A.ID_ACADEMIA
            WHERE A.ID_ACADEMIA = COALESCE(?, A.ID_ACADEMIA)
              AND V.PERFIL='ALUNO' AND A.IMC IS NOT NULL
              AND TIMESTAMPDIFF(YEAR,P.DATA_NASCIMENTO,A.DATA_AVALIACAO)>=18
              AND A.DATA_AVALIACAO=(SELECT MAX(X.DATA_AVALIACAO) FROM AVALIACAO X WHERE X.ID_PESSOA=A.ID_PESSOA AND X.ID_ACADEMIA=A.ID_ACADEMIA)
            GROUP BY AC.ID_ACADEMIA, CLASSIFICACAO ORDER BY CLASSIFICACAO
            """, "Unidade / classificação", "Alunos");
        // Relatório 4: inclui planos sem contratos.
        grafico(graficos, con, academia, "planos", "Planos mais contratados por academia", "BarChart", "Contratos", """
            SELECT CONCAT(A.NOME, ' — ', PL.NOME), COUNT(C.ID_CONTRATO) AS TOTAL
            FROM PLANO PL JOIN ACADEMIA A ON A.ID_ACADEMIA=PL.ID_ACADEMIA
            LEFT JOIN CONTRATO C ON C.ID_PLANO=PL.ID_PLANO AND C.ID_ACADEMIA=PL.ID_ACADEMIA
            WHERE A.ID_ACADEMIA = COALESCE(?, A.ID_ACADEMIA)
            GROUP BY A.ID_ACADEMIA,A.NOME,PL.ID_PLANO,PL.NOME ORDER BY TOTAL DESC
            """, "Unidade / plano", "Contratos");
        // Relatório 5: recebimentos e pendências acumulados por plano.
        grafico(graficos, con, academia, "financeiro", "Desempenho financeiro dos planos", "ColumnChart", "R$", """
            SELECT CONCAT(A.NOME, ' — ', PL.NOME),
                SUM(CASE WHEN PG.ID_COBRANCA IS NOT NULL THEN CB.VALOR ELSE 0 END),
                SUM(CASE WHEN PG.ID_COBRANCA IS NULL AND CB.VENCIMENTO>=CURRENT_DATE THEN CB.VALOR ELSE 0 END),
                SUM(CASE WHEN PG.ID_COBRANCA IS NULL AND CB.VENCIMENTO<CURRENT_DATE THEN CB.VALOR ELSE 0 END)
            FROM PLANO PL JOIN ACADEMIA A ON A.ID_ACADEMIA=PL.ID_ACADEMIA
            LEFT JOIN CONTRATO C ON C.ID_PLANO=PL.ID_PLANO AND C.ID_ACADEMIA=PL.ID_ACADEMIA
            LEFT JOIN COBRANCA CB ON CB.ID_CONTRATO=C.ID_CONTRATO
            LEFT JOIN PAGAMENTO PG ON PG.ID_COBRANCA=CB.ID_COBRANCA
            WHERE A.ID_ACADEMIA = COALESCE(?, A.ID_ACADEMIA)
            GROUP BY A.ID_ACADEMIA,A.NOME,PL.ID_PLANO,PL.NOME ORDER BY A.NOME,PL.NOME
            """, "Unidade / plano", "Recebido", "A receber", "Vencido");
        String html = """
            <!DOCTYPE html><html lang="pt-BR"><head><meta charset="UTF-8">
            <title>Relatórios | Sistema Academia</title>
            <script src="https://www.gstatic.com/charts/loader.js"></script>
            <style>
            *{box-sizing:border-box}body{font:16px system-ui,sans-serif;background:#f2f5f7;color:#182c38;margin:0}
            header{background:#173c46;color:white;padding:32px 5vw}h1{margin:0}main{max-width:1250px;margin:auto;padding:24px}
            section{background:white;border:1px solid #dbe4e8;border-radius:12px;padding:18px;margin-bottom:24px}
            .dupla{display:grid;grid-template-columns:repeat(auto-fit,minmax(320px,1fr));gap:12px}.grafico{height:380px;min-width:0}
            nav a{color:white;margin-right:18px;display:inline-block;margin-top:12px}h2{font-size:21px}small{color:#52646e}
            @media print{section{break-inside:avoid}nav{display:none}body{background:white}}
            </style></head><body><header><h1>Sistema Academia</h1><p>Relatórios de evolução física e gestão de planos</p>
            <nav><a href="#r1">01 Evolução</a><a href="#r2">02 Composição</a><a href="#r3">03 IMC</a><a href="#r4">04 Planos</a><a href="#r5">05 Financeiro</a></nav></header>
            <main><section id="r1"><h2>01 — Evolução individual</h2><div class="dupla">""" + individuais + """
            </div></section>
            <section id="r2"><h2>02 — Composição corporal</h2><div class="grafico" id="composicao"></div><small>Comparação entre primeira e última avaliação na mesma unidade. Massa magra não equivale exclusivamente a músculo.</small></section>
            <section id="r3"><h2>03 — Classificação do IMC</h2><div class="grafico" id="imc"></div><small>Última avaliação de alunos ativos adultos por unidade; IMC não distingue gordura de músculo.</small></section>
            <section id="r4"><h2>04 — Planos contratados</h2><div class="grafico" id="planos"></div><small>Contratos históricos, incluindo planos sem contratação.</small></section>
            <section id="r5"><h2>05 — Desempenho financeiro</h2><div class="grafico" id="financeiro"></div><small>Valores acumulados das cobranças. Pagamento registrado significa quitação integral no modelo atual.</small></section></main>
            <script>
            google.charts.load('current',{packages:['corechart'],language:'pt-BR'});
            google.charts.setOnLoadCallback(desenhar);
            function desenhar(){
            """ + graficos + """
            }
            function mostrar(id,titulo,tipo,unidade,linhas){
                const el=document.getElementById(id);
                if(!el)return;
                if(linhas.length===1){el.textContent='Nenhum registro encontrado para este relatório.';return;}
                if(!linhas.slice(1).some(r=>r.slice(1).some(v=>v!==null))){el.textContent='Sem medidas registradas.';return;}
                try {
                const dados=google.visualization.arrayToDataTable(linhas);
                const opcoes={title:titulo,legend:{position:linhas[0].length>2?'top':'none'},colors:['#247a89','#e3a34f','#af5260'],chartArea:{left:tipo==='BarChart'?'35%':'13%',width:tipo==='BarChart'?'60%':'80%',height:'58%'},
                    hAxis:{title:tipo==='BarChart'?unidade:'',slantedText:true},vAxis:{title:tipo==='BarChart'?'':unidade},pointSize:5};
                const chart=new google.visualization[tipo](el);
                google.visualization.events.addListener(chart,'error',e=>{el.textContent='Erro no gráfico: '+e.message;});
                chart.draw(dados,opcoes);
                } catch(e){el.textContent='Erro no gráfico: '+e.message;}
            }
            window.addEventListener('resize',()=>{if(window.google && google.visualization)desenhar();});
            </script></body></html>
            """;
        return Files.writeString(Files.createTempFile("academia-relatorios-", ".html"), html);
    }

    // Menu do aluno: utiliza automaticamente o ID da sessão autenticada.
    public static void gerarRelatorioIndividual(Connection con, int idPessoaLogada,
            int idAcademia) throws SQLException, IOException {
        gerarRelatorioIndividual(con, idPessoaLogada, idAcademia, idPessoaLogada);
    }

    // Os IDs do solicitante e da unidade devem vir da sessão autenticada, nunca de entrada livre.
    public static void gerarRelatorioIndividual(Connection con, int idPessoaLogada,
            int idAcademia, int idPessoaAvaliada) throws SQLException, IOException {
        String perfil = null;
        try (PreparedStatement ps = con.prepareStatement("""
                SELECT PERFIL FROM VW_PERFIL_EFETIVO
                WHERE ID_PESSOA=? AND ID_ACADEMIA=?
                """)) {
            ps.setInt(1, idPessoaLogada);
            ps.setInt(2, idAcademia);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) perfil = rs.getString(1);
            }
        }
        boolean equipe = "GESTOR".equals(perfil) || "COLABORADOR".equals(perfil);
        if (!equipe && !("ALUNO".equals(perfil) && idPessoaLogada == idPessoaAvaliada))
            throw new SecurityException("Sem permissão para consultar esta avaliação.");
        String nome;
        try (PreparedStatement ps = con.prepareStatement("""
                SELECT P.NOME, P.SOBRENOME FROM PESSOA P JOIN VINCULO V ON V.ID_PESSOA=P.ID_PESSOA
                WHERE V.ID_ACADEMIA=? AND P.ID_PESSOA=?
                """)) {
            ps.setInt(1, idAcademia); ps.setInt(2, idPessoaAvaliada);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new SecurityException("Pessoa sem vínculo nesta unidade.");
                nome = rs.getString(1) + " " + rs.getString(2);
            }
        }
        StringBuilder graficos = new StringBuilder();
        String filtro = " FROM AVALIACAO WHERE ID_ACADEMIA=? AND ID_PESSOA=? ORDER BY DATA_AVALIACAO";
        String data = "SELECT DATE_FORMAT(DATA_AVALIACAO, '%d/%m/%Y'), ";
        grafico(graficos, con, idAcademia, "peso", nome + " — Evolução do peso", "LineChart", "kg",
                data + "PESO_KG" + filtro, idPessoaAvaliada, "Data", "Peso");
        grafico(graficos, con, idAcademia, "imc", nome + " — Evolução do IMC", "LineChart", "IMC",
                data + "IMC" + filtro, idPessoaAvaliada, "Data", "IMC");
        grafico(graficos, con, idAcademia, "percentual", nome + " — Composição corporal percentual", "LineChart", "%",
                data + "GORDURA_PERCENTUAL, MASSA_MAGRA_PERCENTUAL" + filtro, idPessoaAvaliada, "Data", "Gordura", "Massa magra");
        grafico(graficos, con, idAcademia, "massa", nome + " — Composição corporal em kg", "ColumnChart", "kg",
                data + "ROUND(PESO_KG*GORDURA_PERCENTUAL/100,2), ROUND(PESO_KG*MASSA_MAGRA_PERCENTUAL/100,2)" + filtro, idPessoaAvaliada, "Data", "Massa gorda", "Massa magra");
        grafico(graficos, con, idAcademia, "medidas", nome + " — Medidas antropométricas", "LineChart", "cm",
                data + "CINTURA_CM, ABDOMEN_CM, QUADRIL_CM, PEITO_CM, OMBRO_CM, BICEPS_DIREITO_CM, BICEPS_ESQUERDO_CM, COXA_DIREITA_CM, COXA_ESQUERDA_CM" + filtro, idPessoaAvaliada, "Data", "Cintura", "Abdômen", "Quadril", "Peito", "Ombro", "Bíceps D", "Bíceps E", "Coxa D", "Coxa E");
        grafico(graficos, con, idAcademia, "basal", nome + " — Metabolismo basal estimado", "LineChart", "kcal",
                data + "METABOLISMO_BASAL_KCAL" + filtro, idPessoaAvaliada, "Data", "Metabolismo basal");
        String html = """
            <!DOCTYPE html><html lang="pt-BR"><head><meta charset="UTF-8">
            <title>Relatórios | Sistema Academia</title>
            <script src="https://www.gstatic.com/charts/loader.js"></script>
            <style>
            *{box-sizing:border-box}body{font:16px system-ui,sans-serif;background:#f2f5f7;color:#182c38;margin:0}
            header{background:#173c46;color:white;padding:32px 5vw}h1{margin:0}main{max-width:1250px;margin:auto;padding:24px}
            section{background:white;border:1px solid #dbe4e8;border-radius:12px;padding:18px;margin-bottom:24px}
            .dupla{display:grid;grid-template-columns:repeat(auto-fit,minmax(320px,1fr));gap:12px}.grafico{height:380px;min-width:0}
            nav a{color:white;margin-right:18px;display:inline-block;margin-top:12px}h2{font-size:21px}small{color:#52646e}
            @media print{section{break-inside:avoid}nav{display:none}body{background:white}}
            </style></head><body><header><h1>Sistema Academia</h1><p>Acompanhamento individual</p>
            </header><main>
            <section><h2>Evolução do peso</h2><div class="grafico" id="peso"></div></section>
            <section><h2>Evolução do IMC</h2><div class="grafico" id="imc"></div></section>
            <section><h2>Composição corporal percentual</h2><div class="grafico" id="percentual"></div></section>
            <section><h2>Composição corporal em kg</h2><div class="grafico" id="massa"></div></section>
            <section><h2>Medidas antropométricas</h2><div class="grafico" id="medidas"></div></section>
            <section><h2>Metabolismo basal estimado</h2><div class="grafico" id="basal"></div></section>
            </main>
            <script>
            google.charts.load('current',{packages:['corechart'],language:'pt-BR'});
            google.charts.setOnLoadCallback(desenhar);
            function desenhar(){
            """ + graficos + """
            }
            function mostrar(id,titulo,tipo,unidade,linhas){
                const el=document.getElementById(id);
                if(!el)return;
                if(linhas.length===1){el.textContent='Nenhum registro encontrado para este relatório.';return;}
                if(!linhas.slice(1).some(r=>r.slice(1).some(v=>v!==null))){el.textContent='Sem medidas registradas.';return;}
                try {
                const dados=google.visualization.arrayToDataTable(linhas);
                const opcoes={title:titulo,legend:{position:linhas[0].length>2?'top':'none'},colors:['#247a89','#e3a34f','#af5260'],chartArea:{left:tipo==='BarChart'?'35%':'13%',width:tipo==='BarChart'?'60%':'80%',height:'58%'},
                    hAxis:{title:tipo==='BarChart'?unidade:'',slantedText:true},vAxis:{title:tipo==='BarChart'?'':unidade},pointSize:5};
                const chart=new google.visualization[tipo](el);
                google.visualization.events.addListener(chart,'error',e=>{el.textContent='Erro no gráfico: '+e.message;});
                chart.draw(dados,opcoes);
                } catch(e){el.textContent='Erro no gráfico: '+e.message;}
            }
            window.addEventListener('resize',()=>{if(window.google && google.visualization)desenhar();});
            </script></body></html>
            """;
        Path arquivo = Files.writeString(Files.createTempFile("academia-individual-", ".html"), html);
        System.out.println("Relatório individual gerado em " + arquivo);
        abrir(arquivo);
    }

    static void abrir(Path arquivo) throws IOException {
        if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE))
            Desktop.getDesktop().browse(arquivo.toUri());
    }

    // Converte o ResultSet em linhas JavaScript, mantendo os números numéricos.
    private static void grafico(StringBuilder destino, Connection con, Integer academia, String id, String titulo,
            String tipo, String unidade, String sql, String... colunas) throws SQLException {
        grafico(destino, con, academia, id, titulo, tipo, unidade, sql, null, colunas);
    }

    private static void grafico(StringBuilder destino, Connection con, Integer academia, String id, String titulo,
            String tipo, String unidade, String sql, Integer pessoa, String... colunas) throws SQLException {
        StringBuilder dados = new StringBuilder("[[");
        for(int i=0;i<colunas.length;i++) {
            if(i>0) dados.append(',');
            dados.append("{label:").append(texto(colunas[i])).append(",type:")
                 .append(texto(i==0?"string":"number")).append('}');
        }
        dados.append(']');
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setObject(1, academia, Types.INTEGER);
            if (pessoa != null) ps.setInt(2, pessoa);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    dados.append(",[").append(texto(rs.getString(1)));
                    for (int i = 2; i <= colunas.length; i++) {
                        java.math.BigDecimal n = rs.getBigDecimal(i);
                        dados.append(',').append(n == null ? "null" : n.toPlainString());
                    }
                    dados.append(']');
                }
            }
        }
        dados.append(']');
        destino.append("mostrar(").append(texto(id)).append(',').append(texto(titulo)).append(',')
            .append(texto(tipo)).append(',').append(texto(unidade)).append(',').append(dados).append(");\n");
    }

    private static String texto(String s) {
        if(s==null) return "null";
        return "\""+s.replace("\\","\\\\").replace("\"","\\\"").replace("\r","\\r").replace("\n","\\n")
            .replace("\t","\\t").replace("<","\\u003c").replace("\u2028","\\u2028").replace("\u2029","\\u2029")+"\"";
    }
}
