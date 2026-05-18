package com.example;

public abstract class Evento {

    private String nome;

    public Evento(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public abstract String getProgramacao();
}