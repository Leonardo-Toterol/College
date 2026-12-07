package Estruturas;

import Model.RegistroRodada;

public class NodeHistorico {

    private RegistroRodada registro;
    private NodeHistorico proximo;

    public NodeHistorico(RegistroRodada registro) {
        this.registro = registro;
        this.proximo = null;
    }

    public RegistroRodada getRegistro() {
        return registro;
    }

    public void setRegistro(RegistroRodada registro) {
        this.registro = registro;
    }

    public NodeHistorico getProximo() {
        return proximo;
    }

    public void setProximo(NodeHistorico proximo) {
        this.proximo = proximo;
    }
}
