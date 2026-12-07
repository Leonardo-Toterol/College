package Service;

import Model.Jogador;
import java.util.ArrayList;

public class JogadorService {

    private ArrayList<Jogador> jogadores;

    private static final int MIN_JOGADORES = 2;
    private static final int MAX_JOGADORES = 6;

    public JogadorService() {
        jogadores = new ArrayList<>();
    }

    public void cadastrarJogador(String nome, double saldoInicial) {

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O nome do jogador não pode ser vazio."
            );
        }

        if (saldoInicial <= 0) {
            throw new IllegalArgumentException(
                    "O saldo inicial deve ser positivo."
            );
        }

        if (jogadores.size() >= MAX_JOGADORES) {
            throw new IllegalStateException(
                    "Limite de 6 jogadores atingido."
            );
        }

        if (buscarJogador(nome) != null) {
            throw new IllegalArgumentException(
                    "Já existe um jogador com esse nome."
            );
        }

        jogadores.add(new Jogador(nome.trim(), saldoInicial));
    }

    public Jogador buscarJogador(String nome) {

        if (nome == null) {
            return null;
        }

        for (Jogador jogador : jogadores) {

            if (jogador.getNome().equalsIgnoreCase(nome.trim())) {
                return jogador;
            }
        }

        return null;
    }

    public void removerJogador(String nome) {

        Jogador jogador = buscarJogador(nome);

        if (jogador == null) {
            throw new IllegalArgumentException(
                    "Jogador não encontrado."
            );
        }

        if (jogador.getClubes().size() > 0) {
            throw new IllegalStateException(
                    "Não é possível remover um jogador que possui clubes."
            );
        }

        jogadores.remove(jogador);
    }

    public ArrayList<Jogador> listarJogadores() {
        return new ArrayList<>(jogadores);
    }

    public boolean quantidadeMinimaAtingida() {
        return jogadores.size() >= MIN_JOGADORES;
    }

    public int getQuantidadeJogadores() {
        return jogadores.size();
    }

    public Jogador obterJogadorDaVez(int indice) {

        if (indice < 0 || indice >= jogadores.size()) {
            throw new IndexOutOfBoundsException(
                    "Índice de jogador inválido."
            );
        }

        return jogadores.get(indice);
    }
}

