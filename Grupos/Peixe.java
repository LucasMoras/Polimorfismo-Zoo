package Grupos;

import Raiz.Animal;
import Comportamentos.Nadavel;

public abstract class Peixe extends Animal implements Nadavel {

    public Peixe(String nome, double tamanho, double peso) {
        super(nome, tamanho, peso);
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " nadando...");
    }
}