package com.mycompany.newvee;

import java.time.LocalDate;

public class Funcionarios {
    
    private int id;
    private String nome;
    private String cpf;
    private LocalDate dataNasc;
    private String telefone;

    public Funcionarios(int id, String nome, String cpf, LocalDate dataNasc, String telefone){
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.dataNasc= dataNasc;
        this.telefone = telefone;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public LocalDate getDataNasc() {
        return dataNasc;
    }

    public void setDataNasc(LocalDate dataNasc) {
        this.dataNasc = dataNasc;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
    
}
