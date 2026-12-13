package Base;

import Modelo.Carta;

public class NoCarta {

    private Carta carta;
    private NoCarta proximo;

    public NoCarta(Carta carta) {
        this.carta = carta;
    }

    public Carta getCarta() {
        return carta;
    }

    public NoCarta getProximo() {
        return proximo;
    }

    public void setProximo(NoCarta proximo) {
        this.proximo = proximo;
    }
}
