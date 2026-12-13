package Base;

import Enum.TipoCasa;
import Modelo.Clube;

public class Casa {

    private TipoCasa tipo;
    private Clube clube;
    private Casa prev;
    private Casa next;

    public Casa(TipoCasa tipo){
        this.tipo = tipo;
    }

    public Casa(Clube clube) {
        this.tipo = TipoCasa.CLUBE;
        this.clube = clube;
    }

    public Casa getPrev() {
        return prev;
    }

    public void setPrev(Casa prev) {
        this.prev = prev;
    }

    public Casa getNext() {
        return next;
    }

    public void setNext(Casa next) {
        this.next = next;
    }

    public TipoCasa getTipo() {
        return tipo;
    }

    public void setTipo(TipoCasa tipo) {
        this.tipo = tipo;
    }

    public Clube getClube() {
        return clube;
    }

    //Início, Sorte/Revés, Folha Salarial, Premiação de Títulos//
}

