package Animais;

import Grupos.Mamifero;
import Comportamentos.Saltavel;

public class Canguru extends Mamifero implements Saltavel {

    public Canguru(String nome) {
        super(nome, 1.8, 85.0);
    }

    @Override
    public void saltar() {
        System.out.println(getNome() + " pulando com as patas traseiras...");
    }

    @Override
    public void alimentar() {
        System.out.println(getNome() + " pastando...");
    }

    @Override
    public void fazerSom() {
        System.out.println(getNome() + " emitindo sons graves...");
    }

    @Override
    public void dormir() {
        System.out.println(getNome() + " dormindo em pé...");
    }
}