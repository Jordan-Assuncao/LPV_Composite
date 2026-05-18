package com.example;

public class Show extends Evento {

    private int duracao;

    public Show(String nome, int duracao) {
        super(nome);
        this.duracao = duracao;
    }

    @Override
    public String getProgramacao() {
        return "Show: " + this.getNome() +
                " - duração: " + duracao + " min\n";
    }
}