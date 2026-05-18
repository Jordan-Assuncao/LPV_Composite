package com.example;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FestivalTest {

    @Test
    void deveRetornarProgramacaoFestival() {

        EventoComposite palcoRock = new EventoComposite("Palco Rock");

        EventoComposite palcoPop = new EventoComposite("Palco Pop");
        Show show21 = new Show("Banda Alpha", 90);
        palcoPop.addEvento(show21);

        EventoComposite palcoEletronico = new EventoComposite("Palco Eletrônico");
        Show show31 = new Show("DJ Sky", 100);
        Show show32 = new Show("DJ Thunder", 120);

        palcoEletronico.addEvento(show31);
        palcoEletronico.addEvento(show32);

        EventoComposite festivalPrincipal = new EventoComposite("Festival Verão");

        festivalPrincipal.addEvento(palcoRock);
        festivalPrincipal.addEvento(palcoPop);
        festivalPrincipal.addEvento(palcoEletronico);

        Festival festival = new Festival();
        festival.setEvento(festivalPrincipal);

        assertEquals(
                "Evento: Festival Verão\n" +
                "Evento: Palco Rock\n" +
                "Evento: Palco Pop\n" +
                "Show: Banda Alpha - duração: 90 min\n" +
                "Evento: Palco Eletrônico\n" +
                "Show: DJ Sky - duração: 100 min\n" +
                "Show: DJ Thunder - duração: 120 min\n",
                festival.getEvento()
        );
    }

    @Test
    void deveRetornarExcecaoFestivalSemProgramacao() {

        try {

            Festival festival = new Festival();
            festival.getEvento();

            fail();

        } catch (NullPointerException e) {

            assertEquals("Festival sem programação", e.getMessage());
        }
    }
}