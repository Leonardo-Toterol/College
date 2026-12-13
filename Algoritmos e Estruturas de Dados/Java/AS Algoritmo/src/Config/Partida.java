package Config;

import Base.Baralho;
import Base.Historico;
import Base.Tabuleiro;
import Modelo.Clube;
import Modelo.Jogador;
import Modelo.Carta;
import Service.DadosService;

import java.util.ArrayList;

public class Partida {

    private Tabuleiro tabuleiro;
    private Baralho baralho = new Baralho();
    private ArrayList<Clube> clubes = new ArrayList<>();
    private ArrayList<Jogador> jogadores = new ArrayList<>();
    private ArrayList<Carta> cartas = new ArrayList<>();
    private DadosService dadosService = new DadosService();
    private int rodadaAtual = 0;
    private int limiteRodadas = 60;
    private double saldoInicial = 1000000;
    private double patrocinioPorVolta = 100000;
    private int capacidadeHistorico = 10;
    private Historico historico = new Historico(capacidadeHistorico);
    private double maiorTaxaMando = 0;
    private String clubeMaiorTaxa = "";
    private String efeitoTurno = "";
    private boolean modoAutomatico;
    private boolean modoTeste;
    private int sequenciaEliminacao;

    public void registrarTaxaMando(Clube clube, double taxa) {
        if (taxa > maiorTaxaMando) {
            maiorTaxaMando = taxa;
            clubeMaiorTaxa = clube.getNome();
        }
    }

    public String getClubeMaiorTaxa() {
        return clubeMaiorTaxa;
    }

    public void registrarEfeito(String efeito) {
        if (!efeitoTurno.isEmpty()) {
            efeitoTurno += " | ";
        }
        efeitoTurno += efeito;
    }

    public String getEfeitoTurno() {
        return efeitoTurno;
    }

    public void limparEfeitoTurno() {
        efeitoTurno = "";
    }

    public double getMaiorTaxaMando() {
        return maiorTaxaMando;
    }

    public void adicionarJogador(Jogador jogador) {
        jogadores.add(jogador);
    }

    public void removerJogador(Jogador jogador) {
        jogadores.remove(jogador);
    }

    public ArrayList<Jogador> getJogadores() {
        return jogadores;
    }

    public void adicionarClube(Clube clube) {
        clubes.add(clube);
    }

    public void removerClube(Clube clube) {
        clubes.remove(clube);
        if (clube.getProprietario() != null) {
            clube.getProprietario().removerClube(clube);
            clube.setProprietario(null);
        }
        clube.setMultiplicadorPreço(1.0);
    }

    public ArrayList<Clube> getClubes() {
        return clubes;
    }

    public void adicionarCarta(Carta carta) {
        cartas.add(carta);
    }

    public void removerCarta(Carta carta) {
        cartas.remove(carta);
    }

    public ArrayList<Carta> getCartas() {
        return cartas;
    }

    public void montarBaralho() {
        baralho.montarBaralho(cartas);
    }

    public Baralho getBaralho() {
        return baralho;
    }

    public void setTabuleiro(Tabuleiro tabuleiro) {
        this.tabuleiro = tabuleiro;
    }

    public Tabuleiro getTabuleiro() {
        return tabuleiro;
    }

    public DadosService getDadosService() {
        return dadosService;
    }

    public void configurarSemente(long semente) {
        dadosService = new DadosService(semente);
        baralho.setSemente(semente);
    }

    public int getRodadaAtual() {
        return rodadaAtual;
    }

    public void definirDadosManuais(int dado1, int dado2) {
        dadosService.definirDadosManuais(dado1, dado2);
    }

    public void avancarRodada() {
        rodadaAtual++;
    }

    public int getLimiteRodadas() {
        return limiteRodadas;
    }

    public void setLimiteRodadas(int limiteRodadas) {
        this.limiteRodadas = limiteRodadas;
    }

    public double getSaldoInicial() {
        return saldoInicial;
    }

    public void setSaldoInicial(double saldoInicial) {
        this.saldoInicial = saldoInicial;
        for (Jogador jogador : jogadores) {
            jogador.setDinheiro(saldoInicial);
        }
    }

    public double getPatrocinioPorVolta() {
        return patrocinioPorVolta;
    }

    public void setPatrocinioPorVolta(double patrocinioPorVolta) {
        this.patrocinioPorVolta = patrocinioPorVolta;
    }

    public int getCapacidadeHistorico() {
        return capacidadeHistorico;
    }

    public void setCapacidadeHistorico(int capacidadeHistorico) {
        this.capacidadeHistorico = capacidadeHistorico;
        historico.setCapacidade(capacidadeHistorico);
    }

    public Historico getHistorico() {
        return historico;
    }

    public boolean isModoAutomatico() {
        return modoAutomatico;
    }

    public void setModoAutomatico(boolean modoAutomatico) {
        this.modoAutomatico = modoAutomatico;
        if (modoAutomatico) {
            modoTeste = false;
        }
    }

    public boolean isModoTeste() {
        return modoTeste;
    }

    public void setModoTeste(boolean modoTeste) {
        this.modoTeste = modoTeste;
        if (modoTeste) {
            modoAutomatico = false;
        }
    }

    public void eliminarJogador(Jogador jogador) {
        if (jogador.isAtivo()) {
            jogador.setAtivo(false);
            jogador.setOrdemEliminacao(++sequenciaEliminacao);
            for (Clube clube : new ArrayList<>(jogador.getClubesJogador())) {
                jogador.removerClube(clube);
                clube.setProprietario(null);
                clube.setMultiplicadorPreço(1.0);
            }
            jogador.setDinheiro(0);
        }
    }
}


