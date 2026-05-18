package com.example;

import java.util.ArrayList;
import java.util.List;

public class EventoComposite extends Evento {

    private List<Evento> eventos;

    public EventoComposite(String nome) {
        super(nome);
        this.eventos = new ArrayList<>();
    }

    public void addEvento(Evento evento) {
        eventos.add(evento);
    }

    @Override
    public String getProgramacao() {

        String saida = "";

        saida += "Evento: " + this.getNome() + "\n";

        for (Evento evento : eventos) {
            saida += evento.getProgramacao();
        }

        return saida;
    }
}
