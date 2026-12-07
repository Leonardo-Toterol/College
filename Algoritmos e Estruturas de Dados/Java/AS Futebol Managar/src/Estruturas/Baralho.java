package Estruturas;

import Model.Enums.TipoCarta;
import Model.Carta;
public class Baralho {

    private Carta[] cartas;
    private int topo;

    public Baralho(int capacidade) {

        if (capacidade <= 0) {
            throw new IllegalArgumentException(
                    "A capacidade deve ser positiva."
            );
        }

        cartas = new Carta[capacidade];
        topo = -1;
    }

    public void push(Carta carta) {

        if (topo == cartas.length - 1) {
            throw new IllegalStateException("Baralho cheio.");
        }

        topo++;
        cartas[topo] = carta;
    }

    public Carta pop() {

        if (isEmpty()) {
            throw new IllegalStateException("Baralho vazio.");
        }

        Carta carta = cartas[topo];

        cartas[topo] = null;
        topo--;

        return carta;
    }

    public Carta peek() {

        if (isEmpty()) {
            return null;
        }

        return cartas[topo];
    }

    public boolean isEmpty() {
        return topo == -1;
    }

    public int getQuantidade() {
        return topo + 1;
    }

    public int getCapacidade() {
        return cartas.length;
    }
}
