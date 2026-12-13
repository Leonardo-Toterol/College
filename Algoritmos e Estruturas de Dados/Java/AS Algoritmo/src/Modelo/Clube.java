package Modelo;

public class Clube {

    private Jogador proprietario;
    private String nome;
    private double valor;
    private double taxa;
    private double multiplicadorPreço;

    public Clube(String nome, double valor) {
        this.proprietario = null;
        this.nome = nome;
        this.valor = valor;
        this.taxa = valor * 0.10;
        this.multiplicadorPreço = 1.0;
    }

    public Jogador getProprietario() {
        return proprietario;
    }

    public void setProprietario(Jogador proprietario) {
        this.proprietario = proprietario;
    }

    public void setMultiplicadorPreço(double multiplicadorPreço) {
        this.multiplicadorPreço = multiplicadorPreço;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public double getTaxa() {
        return taxa;
    }

    public void setTaxa(double taxa) {
        this.taxa = taxa;
    }

    public double getMultiplicadorPreço() {
        return multiplicadorPreço;
    }
}

