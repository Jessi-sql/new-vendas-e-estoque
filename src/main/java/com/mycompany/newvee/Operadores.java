package com.mycompany.newvee;

/**
 *
 * @author jessi
 */
public class Operadores {
    
    private int id;
    private String nome;
    private String cpf;
    private String tipo;
    
    public Operadores(int id, String nome, String cpf, String tipo){
        
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.tipo = tipo;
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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    
}
