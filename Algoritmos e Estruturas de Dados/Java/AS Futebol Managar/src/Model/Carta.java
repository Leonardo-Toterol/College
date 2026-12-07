package Model;

import Model.Enums.TipoCarta;

public class Carta {

    private int identificacao;
    private String descricao;
    private TipoCarta tipo;
    private double valor;
    private int quantidadeCasas;

    public Carta(
            int identificacao,
            String descricao,
            TipoCarta tipo,
            double valor,
            int quantidadeCasas
    ) {
        this.identificacao = identificacao;
        this.descricao = descricao;
        this.tipo = tipo;
        this.valor = valor;
        this.quantidadeCasas = quantidadeCasas;
    }

    public int getIdentificacao() {
        return identificacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public TipoCarta getTipo() {
        return tipo;
    }

    public double getValor() {
        return valor;
    }

    public int getQuantidadeCasas() {
        return quantidadeCasas;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setTipo(TipoCarta tipo) {
        this.tipo = tipo;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void setQuantidadeCasas(int quantidadeCasas) {
        this.quantidadeCasas = quantidadeCasas;
    }
}

