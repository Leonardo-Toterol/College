package Service;

import Config.Partida;
import Modelo.Carta;
import Modelo.Clube;
import Modelo.Jogador;
import Enum.TipoCarta;
import Enum.TipoCasa;
import Utilitarios.Validador;
import Utilitarios.Formatador;

import java.util.Scanner;

public class CartaService {
    private Partida partida;
    private Scanner scanner;

    public CartaService(Partida partida, Scanner scanner) {
        this.partida = partida;
        this.scanner = scanner;
    }

    public void menuCarta() {
        int opcao;
        do {
            System.out.println("\n===== MENU CARTAS =====");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Remover");
            System.out.println("3 - Editar");
            System.out.println("4 - Listar");
            System.out.println("5 - Voltar");
            opcao = Validador.lerInteiro(scanner, "Escolha uma opção: ");
            switch (opcao) {
                case 1: cadastrarCarta(); break;
                case 2: removerCarta(); break;
                case 3: editarCarta(); break;
                case 4: listarCartas(); break;
                case 5: break;
                default: System.out.println("Opção inválida."); break;
            }
        } while (opcao != 5);
    }

    private TipoCarta escolherTipo() {
        TipoCarta[] tipos = TipoCarta.values();
        for (int i = 0; i < tipos.length; i++) {
            System.out.println((i + 1) + " - " + tipos[i]);
        }
        int opcao = Validador.lerInteiro(scanner, "Tipo da carta: ");
        if (opcao < 1 || opcao > tipos.length) {
            System.out.println("Tipo inválido.");
            return null;
        }
        return tipos[opcao - 1];
    }

    private Carta criarCarta(String nome, TipoCarta tipo) {
        double valor = 0;
        int casas = 0;
        switch (tipo) {
            case RECEBER:
            case RECEBER_DE_JOGADOR:
            case PAGAR:
            case PAGAR_PARA_JOGADOR:
                valor = Validador.lerPositivo(scanner, "Valor: R$ ");
                break;
            case PAGAR_PERCENTUAL_PATRIMONIO:
                valor = Validador.lerPositivo(scanner, "Percentual (ex.: 5 para 5%): ") / 100.0;
                break;
            case AVANCAR:
            case RETROCEDER:
                casas = Validador.lerInteiroPositivo(scanner, "Quantidade de casas: ");
                break;
            case AVANCAR_ATE_INICIO:
                break;
        }
        return new Carta(nome, valor, casas, tipo);
    }

    public void cadastrarCarta() {
String nome = Validador.lerTexto(scanner, "Nome ou descrição da carta: ");
        System.out.println("Tipos disponíveis:");
        TipoCarta tipo = escolherTipo();
        if (tipo == null) return;
        partida.adicionarCarta(criarCarta(nome, tipo));
        System.out.println("Carta cadastrada.");
    }

    public void removerCarta() {
        listarCartas();
        if (partida.getCartas().isEmpty()) return;
        int indice = Validador.lerInteiro(scanner, "Número da carta que deseja remover: ");
        if (indice < 1 || indice > partida.getCartas().size()) {
            System.out.println("Carta inválida.");
            return;
        }
        partida.removerCarta(partida.getCartas().get(indice - 1));
        System.out.println("Carta removida.");
    }

    public void editarCarta() {
        listarCartas();
        if (partida.getCartas().isEmpty()) return;
        int indice = Validador.lerInteiro(scanner, "Número da carta que deseja editar: ");
        if (indice < 1 || indice > partida.getCartas().size()) {
            System.out.println("Carta inválida.");
            return;
        }
        Carta antiga = partida.getCartas().get(indice - 1);
        String nome = Validador.lerTexto(scanner, "Novo nome ou descrição: ");
        System.out.println("Tipos disponíveis:");
        TipoCarta tipo = escolherTipo();
        if (tipo == null) return;
        Carta nova = criarCarta(nome, tipo);
        antiga.setNome(nova.getNome());
        antiga.setTipo(nova.getTipo());
        antiga.setValor(nova.getValor());
        antiga.setNumeroCasas(nova.getNumeroCasas());
        System.out.println("Carta editada.");
    }

    public void listarCartas() {
        if (partida.getCartas().isEmpty()) {
            System.out.println("Não existem cartas cadastradas.");
            return;
        }
        System.out.println("\n--- CARTAS CADASTRADAS ---");
        for (int i = 0; i < partida.getCartas().size(); i++) {
            Carta carta = partida.getCartas().get(i);
            System.out.println((i + 1) + " - " + carta.getNome()
                    + " | Tipo: " + carta.getTipo()
                    + " | Valor: " + carta.getValor()
                    + " | Casas: " + carta.getNumeroCasas());
        }
    }

    public void executarCartaFinanceira(Carta carta, Jogador jogador) {
        FinanceiroService financeiro = new FinanceiroService(partida);
        switch (carta.getTipo()) {
            case RECEBER:
                jogador.setDinheiro(jogador.getDinheiro() + carta.getValor());
                partida.registrarEfeito("Recebeu " + Formatador.moeda(carta.getValor()) + " do banco");
                break;
            case PAGAR:
                partida.registrarEfeito("Pagou " + Formatador.moeda(carta.getValor()) + " ao banco");
                financeiro.cobrar(jogador, carta.getValor(), null);
                break;
            case RECEBER_DE_JOGADOR:
                for (Jogador outro : partida.getJogadores()) {
                    if (outro != jogador && outro.isAtivo()) {
                        financeiro.transferirDinheiro(outro, jogador, carta.getValor());
                    }
                }
                partida.registrarEfeito("Recebeu " + Formatador.moeda(carta.getValor())
                        + " de cada outro jogador ativo, sujeito a falência");
                break;
            case PAGAR_PARA_JOGADOR:
                for (Jogador outro : partida.getJogadores()) {
                    if (!jogador.isAtivo()) break;
                    if (outro != jogador && outro.isAtivo()) {
                        financeiro.transferirDinheiro(jogador, outro, carta.getValor());
                    }
                }
                partida.registrarEfeito("Pagou " + Formatador.moeda(carta.getValor())
                        + " a cada outro jogador ativo, sujeito a falência");
                break;
            case PAGAR_PERCENTUAL_PATRIMONIO:
                double patrimonio = new RelatorioService(partida).calcularPatrimonio(jogador);
                double perda = Math.round(patrimonio * carta.getValor() * 100.0) / 100.0;
                partida.registrarEfeito("Perdeu " + Formatador.moeda(perda)
                        + " (percentual do patrimônio) ao banco");
                financeiro.cobrar(jogador, perda, null);
                break;
            default:
                break;
        }
    }

    public void executarCartaMovimento(Carta carta, Jogador jogador) {
        MovimentoService movimento = new MovimentoService(partida, scanner);
        switch (carta.getTipo()) {
            case AVANCAR:
                movimento.avancar(jogador, carta.getNumeroCasas());
                partida.registrarEfeito("Avançou " + carta.getNumeroCasas() + " casas");
                break;
            case RETROCEDER:
                movimento.retroceder(jogador, carta.getNumeroCasas());
                partida.registrarEfeito("Retrocedeu " + carta.getNumeroCasas() + " casas");
                break;
            case AVANCAR_ATE_INICIO:
                movimento.avancarAteInicio(jogador);
                partida.registrarEfeito("Avançou até o Início e recebeu o patrocínio aplicável");
                break;
            default:
                return;
        }

        if (!jogador.isAtivo()) return;
        boolean comprar = false;
        if (jogador.getCasaAtual().getTipo() == TipoCasa.CLUBE
                && jogador.getCasaAtual().getClube().getProprietario() == null) {
            comprar = movimento.decidirCompra(jogador, jogador.getCasaAtual().getClube());
        }
        String destino = jogador.getCasaAtual().getTipo() == TipoCasa.CLUBE
                ? jogador.getCasaAtual().getClube().getNome()
                : jogador.getCasaAtual().getTipo().toString();
        System.out.println("Destino após a carta: " + destino);
        partida.registrarEfeito("Destino após a carta: " + destino);
        movimento.executarCasaDestino(jogador, comprar, false);
    }

    public void executarCarta(Carta carta, Jogador jogador) {
        switch (carta.getTipo()) {
            case RECEBER:
            case RECEBER_DE_JOGADOR:
            case PAGAR:
            case PAGAR_PARA_JOGADOR:
            case PAGAR_PERCENTUAL_PATRIMONIO:
                executarCartaFinanceira(carta, jogador);
                break;
            case AVANCAR:
            case AVANCAR_ATE_INICIO:
            case RETROCEDER:
                executarCartaMovimento(carta, jogador);
                break;
        }
    }
}



