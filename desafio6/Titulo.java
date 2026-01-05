package br.com.desafio6;

import com.google.gson.GsonBuilder;
import com.google.gson.Gson;

public class Titulo {
    private String nome;
    private int anoLancamento;
    private String autor;
    private boolean incluidoPlano;
    private double duracaoMinutos;

    public Titulo (String nome, int anoLancamento, String autor, boolean incluidoPlano, double duracaoMinutos) {
        this.nome = nome;
        this.anoLancamento = anoLancamento;
        this.autor = autor;
        this.incluidoPlano = incluidoPlano;
        this.duracaoMinutos = duracaoMinutos;
    }

    public String getNome() {
        return nome;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public String getAutor() {
        return autor;
    }

    public boolean isIncluidoPlano() {
        return incluidoPlano;
    }

    public double getDuracaoMinutos() {
        return duracaoMinutos;
    }

    @Override
    public String toString() {
        return "Filme: " + getNome() + "\"" +
                "Lançamento: " + getAnoLancamento() + "\"" +
                "Diretor: " + getAutor() + "\"" +
                "Inluido no plano: " + isIncluidoPlano() + "\"" +
                "Duração: " + getDuracaoMinutos();
    }

}
