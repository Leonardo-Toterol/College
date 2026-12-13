package Base;

public class Historico {
    private NoHistorico inicio;
    private NoHistorico fim;
    private int tamanho;
    private int capacidade;

    public Historico(int capacidade) {
        this.capacidade = Math.max(1, capacidade);
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = Math.max(1, capacidade);
        while (tamanho > this.capacidade) remover();
    }

    public int getCapacidade() { return capacidade; }

    public void adicionar(String registro) {
        NoHistorico novo = new NoHistorico(registro);
        if (inicio == null) {
            inicio = novo;
            fim = novo;
        } else {
            fim.setProximo(novo);
            fim = novo;
        }
        tamanho++;
        if (tamanho > capacidade) remover();
    }

    public String remover() {
        if (inicio == null) return null;
        String registro = inicio.getRegistro();
        inicio = inicio.getProximo();
        tamanho--;
        if (inicio == null) fim = null;
        return registro;
    }

    public int getTamanho() { return tamanho; }

    public void exibir() {
        NoHistorico atual = inicio;
        if (atual == null) {
            System.out.println("Histórico vazio.");
            return;
        }
        while (atual != null) {
            System.out.println(atual.getRegistro());
            atual = atual.getProximo();
        }
    }
}

