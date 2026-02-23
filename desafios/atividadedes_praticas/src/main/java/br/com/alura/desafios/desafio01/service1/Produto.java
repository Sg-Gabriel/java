package br.com.alura.desafios.desafio01.service1;

public class Produto {
    private String nome;

    public Produto(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return nome;
    }
}
