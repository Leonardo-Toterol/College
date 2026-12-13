package Service;

import Config.Partida;
import Modelo.Jogador;
import Utilitarios.Validador;
import Utilitarios.Formatador;

import java.util.Scanner;

public class JogadorService {
    private Partida partida;
    private Scanner scanner;

    public JogadorService(Partida partida, Scanner scanner) {
        this.partida = partida;
        this.scanner = scanner;
    }

    public void menuJogador() {
        int opcao;
        do {
            System.out.println("\n===== MENU JOGADORES =====");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Remover");
            System.out.println("3 - Editar");
            System.out.println("4 - Listar");
            System.out.println("5 - Voltar");
            opcao = Validador.lerInteiro(scanner, "Escolha uma opção: ");
            switch (opcao) {
                case 1: cadastrarJogador(); break;
                case 2: removerJogador(); break;
                case 3: editarJogador(); break;
                case 4: listarJogadores(); break;
                case 5: break;
                default: System.out.println("Opção inválida."); break;
            }
        } while (opcao != 5);
    }

    public void cadastrarJogador() {
        if (partida.getJogadores().size() >= 6) {
            System.out.println("O limite de 6 jogadores foi atingido.");
            return;
        }
        String nome = Validador.lerTexto(scanner, "Nome do jogador: ");
        if (nomeExiste(nome, null)) {
            System.out.println("Já existe um jogador com esse nome.");
            return;
        }
        partida.adicionarJogador(new Jogador(nome, partida.getSaldoInicial()));
        System.out.println("Jogador cadastrado com sucesso.");
    }

    public void removerJogador() {
        listarJogadores();
        if (partida.getJogadores().isEmpty()) return;
        int indice = Validador.lerInteiro(scanner, "Número do jogador que deseja remover: ");
        if (indice < 1 || indice > partida.getJogadores().size()) {
            System.out.println("Jogador inválido.");
            return;
        }
        partida.removerJogador(partida.getJogadores().get(indice - 1));
        System.out.println("Jogador removido com sucesso.");
    }

    public void editarJogador() {
        listarJogadores();
        if (partida.getJogadores().isEmpty()) return;
        int indice = Validador.lerInteiro(scanner, "Número do jogador que deseja editar: ");
        if (indice < 1 || indice > partida.getJogadores().size()) {
            System.out.println("Jogador inválido.");
            return;
        }
        Jogador jogador = partida.getJogadores().get(indice - 1);
        String nome = Validador.lerTexto(scanner, "Novo nome: ");
        if (nomeExiste(nome, jogador)) {
            System.out.println("Já existe um jogador com esse nome.");
            return;
        }
        double dinheiro = Validador.lerDecimal(scanner, "Novo dinheiro: ");
        if (dinheiro <= 0){
            System.out.println("Dinheiro não pode ser 0 ou menor.");
            return;
        }
        jogador.setNome(nome);
        jogador.setDinheiro(dinheiro);
        System.out.println("Jogador editado com sucesso.");
    }

    private boolean nomeExiste(String nome, Jogador ignorado) {
        for (Jogador jogador : partida.getJogadores()) {
            if (jogador != ignorado && jogador.getNome().equalsIgnoreCase(nome)) return true;
        }
        return false;
    }

    public void listarJogadores() {
        if (partida.getJogadores().isEmpty()) {
            System.out.println("Não existem jogadores cadastrados.");
            return;
        }
        System.out.println("\n--- JOGADORES CADASTRADOS ---");
        for (int i = 0; i < partida.getJogadores().size(); i++) {
            Jogador jogador = partida.getJogadores().get(i);
            System.out.println((i + 1) + " - " + jogador.getNome()
                    + " | Saldo: " + Formatador.moeda(jogador.getDinheiro()));
        }
    }
}

