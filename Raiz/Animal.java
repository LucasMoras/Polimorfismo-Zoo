package Raiz;

public abstract class Animal {

    private String nome;
    private double tamanho;
    private double peso;

    public Animal(String nome, double tamanho, double peso) {
        this.nome = nome;
        this.tamanho = tamanho;
        this.peso = peso;
    }

    public String getNome() {
        return nome;
    }

    public abstract void alimentar();

    public abstract void fazerSom();

    public abstract void dormir();
}