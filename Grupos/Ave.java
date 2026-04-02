package Grupos;

import Raiz.Animal;
import Comportamentos.Voavel;

public abstract class Ave extends Animal implements Voavel {

    public Ave(String nome, double tamanho, double peso) {
        super(nome, tamanho, peso);
    }

    @Override
    public void voar() {
        System.out.println(getNome() + " está voando...");
    }
}