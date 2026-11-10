public class No {

    private int dado;
    private No esquerdo;
    private No direito;

    public No(int dado) {
        this.dado = dado;
        this.esquerdo = null;
        this.direito = null;
    }

    public No getEsquerdo() {
        return esquerdo;
    }

    public void setEsquerdo(No esquerdo) {
        this.esquerdo = esquerdo;
    }

    public No getDireito() {
        return direito;
    }

    public void setDireito(No direito) {
        this.direito = direito;
    }

    public int getDado() {
        return dado;
    }

    public void setDado(int dado) {
        this.dado = dado;
    }
}
