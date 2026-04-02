package Raiz;

import Animais.*;
import Comportamentos.*;
import Grupos.Mamifero;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Animal> animais = new ArrayList<>();
        animais.add(new PeixeBoi("Bob"));
        animais.add(new Canguru("Kiko"));
        animais.add(new Pardal("Pedrinho"));
        animais.add(new Salmao("Nemo"));

        System.out.println("=== Zoo Aberto! ===\n");

        System.out.println("Manhã:");
        for (Animal a : animais) {
            System.out.println(a.getNome() + " acordou!");
            a.alimentar();
        }

        System.out.println("\nTarde:");
        for (Animal a : animais) {
            a.fazerSom();
            if (a instanceof Nadavel n)
                n.nadar();
            if (a instanceof Voavel v)
                v.voar();
            if (a instanceof Saltavel s)
                s.saltar();
        }

        System.out.println("\nNoite:");
        for (Animal a : animais) {
            if (a instanceof Mamifero m)
                m.mamar();
            a.dormir();
        }

        System.out.println("\n=== Zoo Fechado! ===");
    }
}