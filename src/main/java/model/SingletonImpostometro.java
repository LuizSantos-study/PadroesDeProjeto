package model;

import java.util.ArrayList;
import java.util.List;

public class SingletonImpostometro {

    //Instância única da própria classe
    private static SingletonImpostometro instancia;

    private List<Contribuicao> contribuicoes;
    private double total;

    //Construtor privado - impede new fora da classe
    private SingletonImpostometro() {
        contribuicoes = new ArrayList<>();
        total = 0;
    }

    //Método de acesso à instância única
    public static SingletonImpostometro getInstancia() {
        if (instancia == null) {
            instancia = new SingletonImpostometro();
        }
        return instancia;
    }

    //Adiciona contribuição
    public void adicionarContribuicao(String nome, double valor) {
        Contribuicao c = new Contribuicao(nome, valor);
        contribuicoes.add(c);
        total += valor;
    }

    //Retorna total acumulado
    public double getTotal() {
        return total;
    }

    //Retorna lista de contribuições
    public List<Contribuicao> getContribuicoes() {
        return contribuicoes;
    }
}
