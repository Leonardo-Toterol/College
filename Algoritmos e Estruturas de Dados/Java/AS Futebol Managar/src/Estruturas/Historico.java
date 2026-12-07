package Estruturas;

import Model.RegistroRodada;

public class Historico {

    private NodeHistorico inicio;
    private NodeHistorico fim;
    private int tamanho;
    private int capacidade;

    public Historico(int capacidade) {

        if (capacidade <= 0) {
            throw new IllegalArgumentException(
                    "A capacidade deve ser positiva."
            );
        }

        this.capacidade = capacidade;
        this.tamanho = 0;
        this.inicio = null;
        this.fim = null;
    }

    public void adicionar(RegistroRodada registro) {

        NodeHistorico novo = new NodeHistorico(registro);

        if (inicio == null) {
            inicio = novo;
            fim = novo;
        } else {
            fim.setProximo(novo);
            fim = novo;
        }

        tamanho++;

        if (tamanho > capacidade) {
            remover();
        }
    }

    public RegistroRodada remover() {

        if (isEmpty()) {
            return null;
        }

        RegistroRodada registro = inicio.getRegistro();

        inicio = inicio.getProximo();
        tamanho--;

        if (inicio == null) {
            fim = null;
        }

        return registro;
    }

    public void exibir() {

        if (isEmpty()) {
            System.out.println("Histórico vazio.");
            return;
        }

        NodeHistorico atual = inicio;

        while (atual != null) {
            System.out.println(atual.getRegistro());
            atual = atual.getProximo();
        }
    }

    public boolean isEmpty() {
        return inicio == null;
    }

    public int getTamanho() {
        return tamanho;
    }

    public int getCapacidade() {
        return capacidade;
    }
}
