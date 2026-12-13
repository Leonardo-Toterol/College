package Service;

import Base.Casa;
import Config.Partida;
import Modelo.Carta;
import Modelo.Clube;
import Modelo.Jogador;
import Enum.TipoCasa;
import Utilitarios.Validador;
import Utilitarios.Formatador;

import java.util.ArrayList;
import java.util.Scanner;

public class MovimentoService {
    private Scanner scanner;
    private Partida partida;
    private FinanceiroService financeiro;

    public MovimentoService(Partida partida, Scanner scanner) {
        this.partida = partida;
        this.financeiro = new FinanceiroService(partida);
        this.scanner = scanner;
    }

    public void avancar(Jogador jogador, int quantidade) {
        for (int i = 0; i < quantidade; i++) {
            Casa proxima = jogador.getCasaAtual().getNext();
            jogador.setCasaAtual(proxima);
            if (proxima.getTipo() == TipoCasa.INICIO) {
                if (jogador.getVoltasPendentes() > 0) {
                    jogador.setVoltasPendentes(jogador.getVoltasPendentes() - 1);
                    System.out.println("Volta pendente compensada; sem patrocínio.");
                    partida.registrarEfeito("Compensou uma volta pendente sem patrocínio");
                } else {
                    financeiro.receberPatrocinio(jogador);
                }
            }
        }
    }

    public void avancarAteInicio(Jogador jogador) {
        int casasPercorridas = 0;
        do {
            avancar(jogador, 1);
            casasPercorridas++;
        } while (jogador.getCasaAtual().getTipo() != TipoCasa.INICIO
                && casasPercorridas <= 100);
    }

    public void retroceder(Jogador jogador, int quantidade) {
        for (int i = 0; i < quantidade; i++) {
            if (jogador.getCasaAtual().getTipo() == TipoCasa.INICIO) {
                jogador.setVoltasPendentes(jogador.getVoltasPendentes() + 1);
                System.out.println("Retrocedeu pelo Início sem receber patrocínio; volta pendente registrada.");
                partida.registrarEfeito("Acumulou uma volta pendente ao sair do Início para trás");
            }
            jogador.setCasaAtual(jogador.getCasaAtual().getPrev());
        }
    }

    public boolean decidirCompra(Jogador jogador, Clube clube) {
        if (partida.isModoAutomatico()) {
            return jogador.getDinheiro() - clube.getValor()
                    > partida.getSaldoInicial() * 0.10;
        }
        int opcao = Validador.lerInteiro(scanner,
                "Deseja comprar " + clube.getNome() + "? (1 - Sim / 2 - Não): ");
        return opcao == 1;
    }

    public void executarCasaClube(Jogador jogador, boolean comprar) {
        Clube clube = jogador.getCasaAtual().getClube();
        Jogador proprietario = clube.getProprietario();

        if (proprietario == jogador) {
            System.out.println("O jogador já é proprietário deste clube.");
            partida.registrarEfeito("Visitou seu próprio clube: " + clube.getNome());
            return;
        }
        if (proprietario != null) {
            financeiro.cobrarTaxa(jogador, clube);
            return;
        }
        if (comprar && financeiro.comprarClube(jogador, clube)) return;

        if (!comprar) System.out.println("O jogador decidiu não comprar o clube.");
        double anterior = clube.getMultiplicadorPreço();
        double novo = Math.min(2.0, Math.round((anterior + 0.1) * 10.0) / 10.0);
        clube.setMultiplicadorPreço(novo);
        partida.registrarEfeito("Clube " + clube.getNome()
                + " valorizou para o multiplicador " + String.format("%.1f", novo));
        System.out.println("Multiplicador da taxa: " + String.format("%.1f", novo));
    }

    public void executarCasaDestino(Jogador jogador, boolean comprar, boolean permitirCarta) {
        Casa casa = jogador.getCasaAtual();
        switch (casa.getTipo()) {
            case INICIO:
                System.out.println("O jogador está na casa Início.");
                partida.registrarEfeito("Terminou o movimento na casa Início");
                break;
            case CLUBE:
                executarCasaClube(jogador, comprar);
                break;
            case SORTE_REVES:
                if (permitirCarta) executarCasaSorteReves(jogador);
                else partida.registrarEfeito("Terminou em Sorte/Revés sem sortear outra carta");
                break;
            case FOLHA_SALARIAL:
                financeiro.pagarFolhaSalarial(jogador);
                break;
            case PREMIACAO_TITULOS:
                financeiro.receberPremiacao(jogador);
                break;
        }
    }

    public void executarCasaSorteReves(Jogador jogador) {
        if (partida.isModoTeste()) {
            ArrayList<Carta> disponiveis = partida.getBaralho().getCartasDisponiveis();
            if (disponiveis.isEmpty()) {
                System.out.println("Nenhuma carta disponível.");
                return;
            }
            System.out.println("Escolha a carta que ficará no topo:");
            for (int i = 0; i < disponiveis.size(); i++) {
                System.out.println((i + 1) + " - " + disponiveis.get(i).getNome());
            }
            int escolha = Validador.lerInteiro(scanner, "Carta: ");
            if (escolha >= 1 && escolha <= disponiveis.size()) {
                partida.getBaralho().colocarNoTopo(disponiveis.get(escolha - 1));
            } else {
                System.out.println("Opção inválida; será usada a carta que já estava no topo.");
            }
        }

        Carta carta = partida.getBaralho().comprarCarta();
        if (carta == null) {
            System.out.println("Nenhuma carta disponível.");
            partida.registrarEfeito("Nenhuma carta disponível no baralho");
            return;
        }
        System.out.println("Carta sorteada: " + carta.getNome());
        partida.registrarEfeito("Carta sorteada: " + carta.getNome());
        new CartaService(partida, scanner).executarCarta(carta, jogador);
        partida.getBaralho().descartarCarta(carta);
    }


    public int[] executarMovimentoNormal(Jogador jogador) {
        int[] resultado = partida.getDadosService().lancarDados();
        avancar(jogador, resultado[0] + resultado[1]);
        return resultado;
    }
}




