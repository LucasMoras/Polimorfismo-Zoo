package Animais;

import Grupos.Peixe;

public class Salmao extends Peixe {

    public Salmao(String nome) {
        super(nome, 0.8, 4.0);
    }

    @Override
    public void alimentar() {
        System.out.println(getNome() + " caçando insetos e pequenos peixes...");
    }

    @Override
    public void fazerSom() {
        System.out.println(getNome() + " não emite sons audíveis...");
    }

    @Override
    public void dormir() {
        System.out.println(getNome() + " descansando com movimentos lentos...");
    }
}