package Modelo;

import Base.Casa;

import java.util.ArrayList;

public class Jogador {

    private String nome;
    private int rodada;
    private Casa casaAtual;
    private int voltasPendentes;
    private double dinheiro;
    private boolean ativo;
    private ArrayList<Clube> clubesJogador;
    private double totalArrecadado;
    private int ordemEliminacao;

    public Jogador(String nome, double dinheiro) {
        this.nome = nome;
        this.rodada = 0;
        this.casaAtual = null;
        this.voltasPendentes = 0;
        this.dinheiro = dinheiro;
        this.ativo = true;
        this.clubesJogador = new ArrayList<>();
        this.totalArrecadado = 0;
        this.ordemEliminacao = 0;
    }

    public String getNome() {
        return nome;
    }

    public double getTotalArrecadado() {
        return totalArrecadado;
    }

    public void setTotalArrecadado(double totalArrecadado) {
        this.totalArrecadado = totalArrecadado;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getVoltasPendentes() {
        return voltasPendentes;
    }

    public void setVoltasPendentes(int voltasPendentes) {
        this.voltasPendentes = voltasPendentes;
    }

    public double getDinheiro() {
        return dinheiro;
    }

    public void setDinheiro(double dinheiro) {
        this.dinheiro = dinheiro;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public ArrayList<Clube> getClubesJogador() {
        return clubesJogador;
    }

    public void adicionarClube(Clube clube) {
        int indice = 0;
        while (indice < clubesJogador.size()
                && clubesJogador.get(indice).getValor() <= clube.getValor()) {
            indice++;
        }
        clubesJogador.add(indice, clube);
    }

    public void removerClube(Clube clube) {
        clubesJogador.remove(clube);
    }

    public Casa getCasaAtual() {
        return casaAtual;
    }

    public void setCasaAtual(Casa casaAtual) {
        this.casaAtual = casaAtual;
    }

    public int getRodada() {
        return rodada;
    }

    public void setRodada(int rodada) {
        this.rodada = rodada;
    }

    public int getOrdemEliminacao() {
        return ordemEliminacao;
    }

    public void setOrdemEliminacao(int ordemEliminacao) {
        this.ordemEliminacao = ordemEliminacao;
    }
}

