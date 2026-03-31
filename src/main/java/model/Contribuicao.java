package model;

public class Contribuicao {
    
    private String nome;
    private double valor;

    //Construtor Contribuicao
    public Contribuicao(String nome, double valor) {
        this.nome = nome;
        this.valor = valor;
    }

    //Get nome
    public String getNome() {
        return nome;
    }

    //Get valor
    public double getValor() {
        return valor;
    }
}
