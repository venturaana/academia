package com.classes.MODEL.DTO;

import java.sql.Date;
import java.sql.Timestamp;
import java.math.BigDecimal;

public class Pessoa {
    private Endereco[] enderecos = new Endereco[0];
    public Endereco[] getEnderecos() { return enderecos.clone(); }
    public void setEnderecos(Endereco[] enderecos) { this.enderecos = enderecos.clone(); }

    private Integer idPessoa;
    private String nome;
    private String sobrenome;
    private String cpf;
    private String cpfLogin;
    private String email;
    private String nacionalidade;
    private Date dataNascimento;
    private String telefone;
    private String profissao;
    private String genero;

    public Integer getIdPessoa() { return idPessoa; }
    public void setIdPessoa(Integer idPessoa) { this.idPessoa = idPessoa; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getSobrenome() { return sobrenome; }
    public void setSobrenome(String sobrenome) { this.sobrenome = sobrenome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getCpfLogin() { return cpfLogin; }
    public void setCpfLogin(String cpfLogin) { this.cpfLogin = cpfLogin; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getNacionalidade() { return nacionalidade; }
    public void setNacionalidade(String nacionalidade) { this.nacionalidade = nacionalidade; }

    public Date getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(Date dataNascimento) { this.dataNascimento = dataNascimento; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getProfissao() { return profissao; }
    public void setProfissao(String profissao) { this.profissao = profissao; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
}
