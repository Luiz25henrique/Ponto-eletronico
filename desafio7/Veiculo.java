package br.com.desafio7;

public class Veiculo {
    private String modelo;
    private int ano;
    private String marca;
    private double quilometrosRodado;
    private boolean disponivelParaVenda;

    //Construtor
    public Veiculo (String modelo, int ano, String marca, double quilometrosRodado, boolean disponivelParaVenda) {
        this.modelo = modelo;
        this.ano = ano;
        this.marca = marca;
        this.quilometrosRodado = quilometrosRodado;
        this.disponivelParaVenda = disponivelParaVenda;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    public String getMarca() {
        return marca;
    }

    public double getQuilometrosRodado() {
        return quilometrosRodado;
    }

    public boolean isDisponivelParaVenda() {
        return disponivelParaVenda;
    }
}
