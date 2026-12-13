package Base;

import Modelo.Jogador;

public class FilaJogadores {
    private NoJogador inicio;
    private NoJogador fim;
    private int tamanho;

    public void enfileirar(Jogador jogador) {
        NoJogador novo = new NoJogador(jogador);
        if (fim == null) {
            inicio = novo;
            fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }
        tamanho++;
    }

    public Jogador desenfileirar() {
        if (inicio == null) return null;
        Jogador jogador = inicio.jogador;
        inicio = inicio.proximo;
        tamanho--;
        if (inicio == null) fim = null;
        return jogador;
    }

    public boolean estaVazia() { return inicio == null; }
    public int getTamanho() { return tamanho; }

    private static class NoJogador {
        private final Jogador jogador;
        private NoJogador proximo;
        private NoJogador(Jogador jogador) { this.jogador = jogador; }
    }
}

