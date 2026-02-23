package br.com.alura.desafios.desafio01.service1;

public class Assinatura {
    private String tipo;

    public Assinatura(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return tipo;
    }
}
