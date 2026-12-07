package Estruturas;

import Model.Enums.TipoCasa;
import Model.Clube;

public class Casa {

    private TipoCasa tipo;
    private String nome;
    private Casa proxima;
    private Casa anterior;
    private Clube clube;

    public Casa(TipoCasa tipo, String nome) {
        this.tipo = tipo;
        this.nome = nome;
        this.proxima = null;
        this.anterior = null;
    }

    public Casa(Clube clube) {
        this.tipo = TipoCasa.CLUBE;
        this.nome = clube.getNome();
        this.clube = clube;
        this.proxima = null;
        this.anterior = null;
    }

    public TipoCasa getTipo() {
        return tipo;
    }

    public void setTipo(TipoCasa tipo) {
        this.tipo = tipo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Casa getProxima() {
        return proxima;
    }

    public void setProxima(Casa proxima) {
        this.proxima = proxima;
    }

    public Casa getAnterior() {
        return anterior;
    }

    public void setAnterior(Casa anterior) {
        this.anterior = anterior;
    }
}
