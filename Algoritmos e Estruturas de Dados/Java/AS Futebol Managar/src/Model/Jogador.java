package Model;

import Estruturas.Casa;
import Model.Enums.StatusJogador;
import java.util.ArrayList;

public class Jogador {

    private String nome;
    private double saldo;
    private Casa posicaoAtual;
    private ArrayList<Clube> clubes;
    private int temporadasCompletas;
    private StatusJogador status;
    private int voltasPendentes;
    private double totalRecebidoTaxas;

    public Jogador(String nome, double saldoInicial) {

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nome inválido."
            );
        }

        if (saldoInicial < 0) {
            throw new IllegalArgumentException(
                    "Saldo inicial inválido."
            );
        }

        this.nome = nome.trim();
        this.saldo = saldoInicial;
        this.posicaoAtual = null;
        this.clubes = new ArrayList<>();
        this.temporadasCompletas = 0;
        this.status = StatusJogador.ATIVO;
        this.voltasPendentes = 0;
        this.totalRecebidoTaxas = 0.0;
    }

    public String getNome() {
        return nome;
    }

    public double getSaldo() {
        return saldo;
    }

    public Casa getPosicaoAtual() {
        return posicaoAtual;
    }

    public ArrayList<Clube> getClubes() {
        return new ArrayList<>(clubes);
    }

    public int getTemporadasCompletas() {
        return temporadasCompletas;
    }

    public StatusJogador getStatus() {
        return status;
    }

    public int getVoltasPendentes() {
        return voltasPendentes;
    }

    public double getTotalRecebidoTaxas() {
        return totalRecebidoTaxas;
    }

    public void setSaldo(double saldo) {

        if (saldo < 0) {
            throw new IllegalArgumentException(
                    "O saldo não pode ser negativo."
            );
        }

        this.saldo = saldo;
    }

    public void setPosicaoAtual(Casa posicaoAtual) {
        this.posicaoAtual = posicaoAtual;
    }

    public void setStatus(StatusJogador status) {
        this.status = status;
    }

    public boolean podePagar(double valor) {
        return valor >= 0 && saldo >= valor;
    }

    public void adicionarSaldo(double valor) {

        if (valor < 0) {
            throw new IllegalArgumentException(
                    "Valor inválido."
            );
        }

        saldo += valor;
    }

    public void retirarSaldo(double valor) {

        if (valor < 0 || !podePagar(valor)) {
            throw new IllegalArgumentException(
                    "Saldo insuficiente ou valor inválido."
            );
        }

        saldo -= valor;
    }

    public void adicionarClube(Clube clube) {

        if (clube != null && !clubes.contains(clube)) {
            clubes.add(clube);
        }
    }

    public void removerClube(Clube clube) {
        clubes.remove(clube);
    }

    public void adicionarTemporada() {
        temporadasCompletas++;
    }

    public void adicionarVoltaPendente() {
        voltasPendentes++;
    }

    public void removerVoltaPendente() {

        if (voltasPendentes > 0) {
            voltasPendentes--;
        }
    }

    public void adicionarTaxaRecebida(double valor) {

        if (valor < 0) {
            throw new IllegalArgumentException(
                    "Valor inválido."
            );
        }

        totalRecebidoTaxas += valor;
    }

    public boolean estaAtivo() {
        return status == StatusJogador.ATIVO;
    }
}
