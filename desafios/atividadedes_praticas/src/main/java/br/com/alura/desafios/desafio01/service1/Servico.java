package br.com.alura.desafios.desafio01.service1;

public class Servico {
    private String descricao;

    public Servico(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
