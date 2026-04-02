package Grupos;

import Raiz.Animal;

public abstract class Mamifero extends Animal {

    private boolean temPelos;

    public Mamifero(String nome, double tamanho, double peso) {
        super(nome, tamanho, peso);
        this.temPelos = true;
    }

    public void mamar() {
        System.out.println(getNome() + " está mamando...");
    }
}