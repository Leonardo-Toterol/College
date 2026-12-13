package Service;

import Base.Casa;
import Base.FilaJogadores;
import Config.Partida;
import Modelo.Clube;
import Modelo.Jogador;
import Enum.TipoCasa;
import Utilitarios.Validador;
import Utilitarios.Formatador;

import java.util.Scanner;

public class TurnoService {
    private Partida partida;
    private MovimentoService movimento;
    private Scanner scanner;
    private FilaJogadores filaTurno = new FilaJogadores();

    public TurnoService(Partida partida, Scanner scanner) {
        this.partida = partida;
        this.scanner = scanner;
        this.movimento = new MovimentoService(partida, scanner);
    }

    public void menuExecucao() {
        while (true) {
            if (fimDePartida()) {
                System.out.println("A partida chegou ao fim.");
                new RelatorioService(partida).exibirRelatorioFinal();
                return;
            }
            System.out.println("\n===== MENU DA PARTIDA =====");
            System.out.println("1 - Jogar próximo turno");
            if (partida.isModoAutomatico()) System.out.println("2 - Simular automaticamente até o fim");
            System.out.println("3 - Exibir estado do jogo");
            System.out.println("4 - Exibir histórico");
            System.out.println("0 - Encerrar partida");
            int opcao = Validador.lerInteiro(scanner, "Escolha uma opção: ");
            switch (opcao) {
                case 1: jogarProximoTurno(); break;
                case 2:
                    if (partida.isModoAutomatico()) {
                        executarPartida(partida.getLimiteRodadas());
                    } else {
                        System.out.println("Essa opção exige o modo automático.");
                    }
                    if (fimDePartida()) {
                        new RelatorioService(partida).exibirRelatorioFinal();
                        return;
                    }
                    break;
                case 3: exibirEstado(); break;
                case 4: exibirHistorico(); break;
                case 0:
                    System.out.println("Partida encerrada pelo usuário.");
                    new RelatorioService(partida).exibirRelatorioFinal();
                    return;
                default: System.out.println("Opção inválida."); break;
            }
        }
    }

    private boolean fimDePartida() {
        return partida.getRodadaAtual() >= partida.getLimiteRodadas()
                || existeApenasUmJogadorAtivo();
    }

    public int[] movimentarJogador(Jogador jogador) {
        if (partida.isModoTeste()) {
            int dado1 = lerDado("Primeiro dado (1 a 6): ");
            int dado2 = lerDado("Segundo dado (1 a 6): ");
            partida.definirDadosManuais(dado1, dado2);
        }
        return movimento.executarMovimentoNormal(jogador);
    }

    private int lerDado(String mensagem) {
        while (true) {
            int dado = Validador.lerInteiro(scanner, mensagem);
            if (dado >= 1 && dado <= 6) return dado;
            System.out.println("O dado deve estar entre 1 e 6.");
        }
    }

    private String nomeCasa(Casa casa) {
        if (casa == null) return "Sem posição";
        if (casa.getTipo() == TipoCasa.CLUBE) return casa.getClube().getNome();
        return casa.getTipo().toString();
    }

    private void executarCasaDestino(Jogador jogador) {
        boolean comprar = false;
        if (jogador.getCasaAtual().getTipo() == TipoCasa.CLUBE) {
            Clube clube = jogador.getCasaAtual().getClube();
            if (clube.getProprietario() == null) comprar = movimento.decidirCompra(jogador, clube);
        }
        movimento.executarCasaDestino(jogador, comprar, true);
    }

    public void executarTurno(Jogador jogador) {
        if (!jogador.isAtivo()) return;
        partida.limparEfeitoTurno();
        double saldoAntes = jogador.getDinheiro();

        System.out.println("\n--- TURNO DE " + jogador.getNome() + " ---");
        System.out.println("Saldo antes: " + Formatador.moeda(saldoAntes));
        int[] dados = movimentarJogador(jogador);
        System.out.println("Dados: " + dados[0] + " e " + dados[1]);

        String destino = nomeCasa(jogador.getCasaAtual());
        System.out.println("Casa de destino: " + destino);
        executarCasaDestino(jogador);

        double saldoDepois = jogador.getDinheiro();
        System.out.println("Efeito aplicado: " + partida.getEfeitoTurno());
        System.out.println("Saldo depois: " + Formatador.moeda(saldoDepois));
        if (!jogador.isAtivo()) System.out.println("O jogador foi eliminado da partida.");

        String registro = "Rodada " + (partida.getRodadaAtual() + 1)
                + " | Jogador: " + jogador.getNome()
                + " | Dados: " + dados[0] + " e " + dados[1]
                + " | Destino: " + destino
                + " | Efeito: " + partida.getEfeitoTurno()
                + " | Saldo antes: " + Formatador.moeda(saldoAntes)
                + " | Saldo depois: " + Formatador.moeda(saldoDepois);
        partida.getHistorico().adicionar(registro);
    }

    private void prepararFilaRodada() {
        if (!filaTurno.estaVazia()) return;
        for (Jogador jogador : partida.getJogadores()) {
            if (jogador.isAtivo()) filaTurno.enfileirar(jogador);
        }
    }

    public void jogarProximoTurno() {
        if (fimDePartida()) return;
        prepararFilaRodada();
        Jogador jogador = filaTurno.desenfileirar();
        if (jogador != null && jogador.isAtivo()) executarTurno(jogador);
        if (filaTurno.estaVazia()) {
            partida.avancarRodada();
            if (!fimDePartida()) prepararFilaRodada();
        }
    }

    public boolean existeApenasUmJogadorAtivo() {
        int ativos = 0;
        for (Jogador jogador : partida.getJogadores()) if (jogador.isAtivo()) ativos++;
        return ativos <= 1;
    }

    public void executarPartida(int limiteRodadas) {
        while (partida.getRodadaAtual() < limiteRodadas
                && !existeApenasUmJogadorAtivo()) {
            jogarProximoTurno();
        }
        System.out.println("Simulação concluída.");
    }

    public void exibirEstado() {
        System.out.println("\n===== ESTADO DA PARTIDA =====");
        System.out.println("Rodada atual: " + Math.min(partida.getRodadaAtual() + 1,
                partida.getLimiteRodadas()) + " / " + partida.getLimiteRodadas());
        for (Jogador jogador : partida.getJogadores()) {
            System.out.println(jogador.getNome()
                    + " | Status: " + (jogador.isAtivo() ? "ativo" : "eliminado")
                    + " | Saldo: " + Formatador.moeda(jogador.getDinheiro())
                    + " | Clubes: " + jogador.getClubesJogador().size()
                    + " | Posição: " + nomeCasa(jogador.getCasaAtual()));
        }
    }

    public void exibirHistorico() {
        System.out.println("\n--- HISTÓRICO DA PARTIDA ---");
        partida.getHistorico().exibir();
    }
}

