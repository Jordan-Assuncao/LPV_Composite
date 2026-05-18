package com.example;

public class Festival {

    private Evento evento;

    public void setEvento(Evento evento) {
        this.evento = evento;
    }

    public String getEvento() {

        if (evento == null) {
            throw new NullPointerException("Festival sem programação");
        }

        return evento.getProgramacao();
    }
}
