package Modelo;

import Enum.TipoCarta;

public class Carta {

    private String nome;
    private double valor;
    private int numeroCasas;
    private TipoCarta tipo;

    public Carta(String nome, double valor, int numeroCasas, TipoCarta tipo) {
        this.nome = nome;
        this.valor = valor;
        this.numeroCasas = numeroCasas;
        this.tipo = tipo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void setNumeroCasas(int numeroCasas) {
        this.numeroCasas = numeroCasas;
    }

    public void setTipo(TipoCarta tipo) {
        this.tipo = tipo;
    }

    public double getValor() {
        return valor;
    }

    public int getNumeroCasas() {
        return numeroCasas;
    }

    public TipoCarta getTipo() {
        return tipo;
    }
}

