package Estruturas;

import Model.Enums.TipoCasa;
import Model.Enums.TipoCarta;
import Model.Clube;

public class Tabuleiro {

    private Casa inicio;
    private Casa fim;
    private int tamanho;

    public Tabuleiro() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }

    public void adicionarCasa(TipoCasa tipo, String nome) {

        Casa novaCasa = new Casa(tipo, nome);

        inserirNoFinal(novaCasa);
    }

    public void adicionarClube(Clube clube) {

        if (clube == null) {
            throw new IllegalArgumentException(
                    "O clube não pode ser nulo."
            );
        }

        Casa novaCasa = new Casa(clube);

        inserirNoFinal(novaCasa);
    }

    private void inserirNoFinal(Casa novaCasa) {

        if (inicio == null) {

            inicio = novaCasa;
            fim = novaCasa;

            novaCasa.setProxima(novaCasa);
            novaCasa.setAnterior(novaCasa);

        } else {

            novaCasa.setAnterior(fim);
            novaCasa.setProxima(inicio);

            fim.setProxima(novaCasa);
            inicio.setAnterior(novaCasa);

            fim = novaCasa;
        }

        tamanho++;
    }

    public Casa getInicio() {
        return inicio;
    }

    public Casa getFim() {
        return fim;
    }

    public int getTamanho() {
        return tamanho;
    }

    public void exibirFrente() {

        if (inicio == null) {
            System.out.println("Tabuleiro vazio.");
            return;
        }

        Casa atual = inicio;

        do {
            System.out.println(
                    atual.getTipo() + " - " + atual.getNome()
            );

            atual = atual.getProxima();

        } while (atual != inicio);
    }

    public void exibirTras() {

        if (fim == null) {
            System.out.println("Tabuleiro vazio.");
            return;
        }

        Casa atual = fim;

        do {
            System.out.println(
                    atual.getTipo() + " - " + atual.getNome()
            );

            atual = atual.getAnterior();

        } while (atual != fim);
    }
}



