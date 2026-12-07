package Model;

public class Clube {

    private String nome;
    private double valorAquisicao;
    private double taxaMandoBase;
    private Jogador proprietario;
    private double multiplicadorTaxa;

    public Clube(String nome, double valorAquisicao, double taxaMandoBase) {
        this.nome = nome;
        this.valorAquisicao = valorAquisicao;
        this.taxaMandoBase = taxaMandoBase;
        this.proprietario = null;
        this.multiplicadorTaxa = 1.0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getValorAquisicao() {
        return valorAquisicao;
    }

    public void setValorAquisicao(double valorAquisicao) {
        this.valorAquisicao = valorAquisicao;
    }

    public double getTaxaMandoBase() {
        return taxaMandoBase;
    }

    public void setTaxaMandoBase(double taxaMandoBase) {
        this.taxaMandoBase = taxaMandoBase;
    }

    public Jogador getProprietario() {
        return proprietario;
    }

    public void setProprietario(Jogador proprietario) {
        this.proprietario = proprietario;
    }

    public double getMultiplicadorTaxa() {
        return multiplicadorTaxa;
    }

    public void setMultiplicadorTaxa(double multiplicadorTaxa) {
        this.multiplicadorTaxa = multiplicadorTaxa;
    }

    public boolean temProprietario() {
        return proprietario != null;
    }

    public double calcularTaxaMando() {
        return Math.round(
                taxaMandoBase * multiplicadorTaxa * 100.0
        ) / 100.0;
    }

    public void aumentarMultiplicador() {

        if (multiplicadorTaxa < 2.0) {
            multiplicadorTaxa = Math.min(
                    multiplicadorTaxa + 0.1,
                    2.0
            );
        }
    }

    public void resetarMultiplicador() {
        multiplicadorTaxa = 1.0;
    }
}

