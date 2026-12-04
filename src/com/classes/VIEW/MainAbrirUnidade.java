package com.classes.VIEW;
import com.classes.Conexao.Conexao;
import com.classes.MODEL.DTO.*;
import com.classes.MODEL.DAO.MySQL.*;
import java.sql.*;
import java.util.*;
/** Cadastro administrativo inicial, executado pelo responsável pela implantação. */
public class MainAbrirUnidade {
    public static void main(String[] args) throws SQLException {
        Entrada entrada=new Entrada();
        Formularios forms=new Formularios(entrada);
        try(Connection c=Conexao.conectar()) {
            c.setAutoCommit(false);
            try {
                Academia unidade=forms.lerAcademia();
                new AcademiaDAO().inserir(c,unidade);
                ConsultaDAO consultas=new ConsultaDAO(c);
                for(String funcao : Arrays.asList("GESTOR","COLABORADOR")) {
                    String cpf=entrada.lerString("CPF do "+funcao,true).replace(".","").replace("-","");
                    List<Map<String,Object>> registros=consultas.pesquisar("SELECT ID_PESSOA FROM PESSOA WHERE CPF_LOGIN=?",cpf);
                    int pessoa;
                    if(registros.isEmpty()) {
                        Pessoa nova=forms.lerPessoa("ID_PESSOA", "CPF");
                        nova.setCpf(cpf);
                        new PessoaDAO().inserir(c,nova);
                        pessoa=nova.getIdPessoa();
                    } else pessoa=((Number)registros.get(0).get("ID_PESSOA")).intValue();
                    List<Map<String,Object>> vinculos=consultas.pesquisar("SELECT ID_PESSOA FROM VINCULO WHERE ID_PESSOA=? AND ID_ACADEMIA=?",pessoa,unidade.getIdAcademia());
                    if(vinculos.isEmpty()) {
                        Vinculo v=new Vinculo(); v.setIdAcademia(unidade.getIdAcademia()); v.setIdPessoa(pessoa);
                        new VinculoDAO().inserir(c,v);
                    }
                    Atuacao a=new Atuacao(); a.setIdAcademia(unidade.getIdAcademia()); a.setIdPessoa(pessoa);
                    a.setIdAtuacao(entrada.lerInteger("Novo ID de atuação",true));
                    a.setFuncao(funcao); a.setDataInicio((java.sql.Date)consultas.valor("SELECT CURRENT_DATE"));
                    new AtuacaoDAO().inserir(c,a);
                }
                c.commit(); System.out.println("Unidade aberta.");
            } catch(SQLException | RuntimeException e) { c.rollback(); throw e; }
        }
    }
}
