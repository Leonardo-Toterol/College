package Base;

import Modelo.Jogador;
import Enum.TipoCasa;

public class Tabuleiro {

    private Jogador turno;
    private Casa atual;


    public void adicionarCasa(Casa casa) {

        if (atual == null) {
            atual = casa;
            casa.setNext(casa);
            casa.setPrev(casa);
        } else {
            Casa ultima = atual.getPrev();

            ultima.setNext(casa);
            casa.setPrev(ultima);

            casa.setNext(atual);
            atual.setPrev(casa);
        }
    }

    public Casa getCasaInicio() {

        if (atual == null) {
            return null;
        }

        Casa casa = atual;

        do {
            if (casa.getTipo() == TipoCasa.INICIO) {
                return casa;
            }

            casa = casa.getNext();

        } while (casa != atual);

        return null;
    }


}

