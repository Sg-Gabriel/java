package br.com.alura.desafios.desafio01.service1;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Tarefa {
    private String descricao;
    private boolean concluida;
    private String pessoaResponsavel;

    @JsonCreator
    public Tarefa(@JsonProperty("descricao") String descricao,
                  @JsonProperty("concluida") boolean concluida,
                  @JsonProperty("pessoaResponsavel") String pessoaResponsavel) {
        this.descricao = descricao;
        this.concluida = concluida;
        this.pessoaResponsavel = pessoaResponsavel;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public String getPessoaResponsavel() {
        return pessoaResponsavel;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }

    public void setPessoaResponsavel(String pessoaResponsavel) {
        this.pessoaResponsavel = pessoaResponsavel;
    }

    @Override
    public String toString() {
        return " descrição: " + getDescricao() +
                "\n pessoa responsável: " + getPessoaResponsavel() +
                "\n tarefa concluída: " + isConcluida();
    }
}
