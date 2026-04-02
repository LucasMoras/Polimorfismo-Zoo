package Animais;

import Grupos.Mamifero;
import Comportamentos.Nadavel;

public class PeixeBoi extends Mamifero implements Nadavel {

    public PeixeBoi(String nome) {
        super(nome, 3.0, 500.0);
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " nadando lentamente...");
    }

    @Override
    public void alimentar() {
        System.out.println(getNome() + " comendo plantas aquáticas...");
    }

    @Override
    public void fazerSom() {
        System.out.println(getNome() + " emitindo chiados...");
    }

    @Override
    public void dormir() {
        System.out.println(getNome() + " dormindo perto da superfície...");
    }
}