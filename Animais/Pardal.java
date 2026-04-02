package Animais;

import Grupos.Ave;

public class Pardal extends Ave {

    public Pardal(String nome) {
        super(nome, 0.15, 0.03);
    }

    @Override
    public void alimentar() {
        System.out.println(getNome() + " bicando sementes e insetos...");
    }

    @Override
    public void fazerSom() {
        System.out.println(getNome() + " cantando: piu piu piu...");
    }

    @Override
    public void dormir() {
        System.out.println(getNome() + " dormindo no galho com a cabeça sob a asa...");
    }
}