package br.com.alura.desafios.desafio01.service1;

public class Avaliacao<T> {
    private T avaliado;
    private int nota;
    private String comentarioNota;

    public Avaliacao(T avaliado, int nota, String comentarioNota) {
        this.avaliado = avaliado;
        this.nota = nota;
        this.comentarioNota = comentarioNota;
    }

    public T getAvaliado() {
        return avaliado;
    }

    public void setAvaliado(T avaliado) {
        this.avaliado = avaliado;
    }

    public int getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    public String getComentarioNota() {
        return comentarioNota;
    }

    public void setComentarioNota(String comentarioNota) {
        this.comentarioNota = comentarioNota;
    }

    @Override
    public String toString() {
        return "Avaliacao{" +
                "avaliado=" + avaliado +
                ", nota=" + nota +
                ", comentarioNota='" + comentarioNota + '\'' +
                '}';
    }
}
