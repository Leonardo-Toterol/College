package Config;

import Service.*;
import Utilitarios.Validador;
import Modelo.Carta;

import java.util.Scanner;

public class Configuracoes {
    private Partida partida;

    public Configuracoes(Partida partida) {
        this.partida = partida;
    }

    public void menuConfiguracoes() {
        Scanner scanner = new Scanner(System.in);
        JogadorService jogadores = new JogadorService(partida, scanner);
        ClubeService clubes = new ClubeService(partida, scanner);
        CasaService casas = new CasaService(partida);
        CartaService cartas = new CartaService(partida, scanner);
        DadosTeste dadosTeste = new DadosTeste(partida);

        while (true) {
            System.out.println("\n===== FUTEBOL MANAGER — Menu Principal =====");
            System.out.println("1 - Jogadores");
            System.out.println("2 - Clubes");
            System.out.println("3 - Cartas");
            System.out.println("4 - Carregar dados de teste");
            System.out.println("5 - Configurar semente aleatória");
            System.out.println("6 - Configurar partida");
            System.out.println("7 - Selecionar modo (manual, automático ou teste)");
            System.out.println("0 - Iniciar partida");
            int opcao = Validador.lerInteiro(scanner, "Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    jogadores.menuJogador();
                    break;
                case 2:
                    clubes.menuClube();
                    break;
                case 3:
                    cartas.menuCarta();
                    break;
                case 4:
                    if (dadosTeste.carregarDados()) {
                        casas.montarTabuleiro();
                        System.out.println("Dados de teste carregados.");
                    }
                    break;
                case 5:
                    partida.configurarSemente(Validador.lerLong(scanner, "Informe a semente: "));
                    System.out.println("Semente configurada.");
                    break;
                case 6:
                    configurarPartida(scanner);
                    break;
                case 7:
                    configurarModo(scanner);
                    break;
                case 0:
                    if (!validarPartida()) break;
                    casas.montarTabuleiro();
                    partida.montarBaralho();
                    System.out.println("Partida iniciada no modo " + nomeModo() + ".");
                    new TurnoService(partida, scanner).menuExecucao();
                    return;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        }
    }

    private void configurarPartida(Scanner scanner) {
        partida.setSaldoInicial(Validador.lerPositivo(scanner, "Saldo inicial: R$ "));
        partida.setPatrocinioPorVolta(Validador.lerPositivo(scanner, "Patrocínio por volta: R$ "));
        partida.setLimiteRodadas(Validador.lerInteiroPositivo(scanner, "Máximo de rodadas: "));
        partida.setCapacidadeHistorico(Validador.lerInteiroPositivo(scanner, "Capacidade do histórico: "));
        System.out.println("Configurações atualizadas.");
    }

    private void configurarModo(Scanner scanner) {
        System.out.println("1 - Manual");
        System.out.println("2 - Automático");
        System.out.println("3 - Teste (dados e carta do topo escolhidos manualmente)");
        int modo = Validador.lerInteiro(scanner, "Modo: ");
        if (modo == 1) {
            partida.setModoAutomatico(false);
            partida.setModoTeste(false);
        } else if (modo == 2) {
            partida.setModoAutomatico(true);
        } else if (modo == 3) {
            partida.setModoTeste(true);
        } else {
            System.out.println("Opção inválida.");
            return;
        }
        System.out.println("Modo selecionado: " + nomeModo() + ".");
    }

    private String nomeModo() {
        if (partida.isModoAutomatico()) return "automático";
        if (partida.isModoTeste()) return "teste";
        return "manual";
    }

    private boolean validarPartida() {
        if (partida.getJogadores().size() < 2 || partida.getJogadores().size() > 6) {
            System.out.println("Cadastre de 2 a 6 jogadores.");
            return false;
        }
        if (partida.getClubes().size() < 10 || partida.getClubes().size() > 40) {
            System.out.println("Cadastre de 10 a 40 clubes.");
            return false;
        }
        int ganhos = 0;
        int perdas = 0;
        for (Carta carta : partida.getCartas()) {
            switch (carta.getTipo()) {
                case RECEBER:
                case RECEBER_DE_JOGADOR:
                case AVANCAR:
                case AVANCAR_ATE_INICIO:
                    ganhos++;
                    break;
                case PAGAR:
                case PAGAR_PARA_JOGADOR:
                case PAGAR_PERCENTUAL_PATRIMONIO:
                case RETROCEDER:
                    perdas++;
                    break;
            }
        }
        if (partida.getCartas().size() < 12 || ganhos < 6 || perdas < 6) {
            System.out.println("O baralho precisa de 12 cartas: ao menos 6 de ganho/avanço e 6 de perda/retrocesso.");
            return false;
        }
        return true;
    }
}

