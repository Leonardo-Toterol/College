package Base;

import Modelo.Carta;

import java.util.ArrayList;
import java.util.Random;

public class Baralho {

    private NoCarta topo;
    private NoCarta topoDescarte;
    private Random random = new Random();

    public void setSemente(long semente) {
        random = new Random(semente);
    }

    public void empilharCarta(Carta carta) {
        NoCarta novoNo = new NoCarta(carta);
        novoNo.setProximo(topo);
        topo = novoNo;
    }

    public Carta comprarCarta() {
        if (topo == null) {
            while (topoDescarte != null) {
                Carta carta = topoDescarte.getCarta();
                topoDescarte = topoDescarte.getProximo();
                empilharCarta(carta);
            }
            embaralharBaralho();
        }

        if (topo == null) {
            return null;
        }

        Carta carta = topo.getCarta();
        topo = topo.getProximo();
        return carta;
    }

    public void descartarCarta(Carta carta) {
        NoCarta novoNo = new NoCarta(carta);
        novoNo.setProximo(topoDescarte);
        topoDescarte = novoNo;
    }

    public void embaralharBaralho() {
        ArrayList<Carta> cartas = new ArrayList<>();
        while (topo != null) {
            cartas.add(topo.getCarta());
            topo = topo.getProximo();
        }

        for (int i = cartas.size() - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            Carta temporaria = cartas.get(i);
            cartas.set(i, cartas.get(j));
            cartas.set(j, temporaria);
        }

        for (Carta carta : cartas) {
            empilharCarta(carta);
        }
    }

    public void montarBaralho(ArrayList<Carta> cartas) {
        topo = null;
        topoDescarte = null;
        for (Carta carta : cartas) {
            empilharCarta(carta);
        }
        embaralharBaralho();
    }

    public ArrayList<Carta> getCartasDisponiveis() {
        if (topo == null && topoDescarte != null) {
            while (topoDescarte != null) {
                Carta carta = topoDescarte.getCarta();
                topoDescarte = topoDescarte.getProximo();
                empilharCarta(carta);
            }
            embaralharBaralho();
        }

        ArrayList<Carta> cartas = new ArrayList<>();
        NoCarta atual = topo;
        while (atual != null) {
            cartas.add(atual.getCarta());
            atual = atual.getProximo();
        }
        return cartas;
    }

    public boolean colocarNoTopo(Carta carta) {
        NoCarta anterior = null;
        NoCarta atual = topo;
        while (atual != null && atual.getCarta() != carta) {
            anterior = atual;
            atual = atual.getProximo();
        }
        if (atual == null) {
            return false;
        }
        if (anterior != null) {
            anterior.setProximo(atual.getProximo());
            atual.setProximo(topo);
            topo = atual;
        }
        return true;
    }

    public boolean estaVazio() {
        return topo == null && topoDescarte == null;
    }

    public boolean descarteVazio() {
        return topoDescarte == null;
    }
}

