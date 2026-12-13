package Service;

import Config.Partida;
import Modelo.Clube;
import Modelo.Jogador;
import Utilitarios.Validador;
import Utilitarios.Formatador;

import java.util.Scanner;

public class ClubeService {
    private Partida partida;
    private Scanner scanner;

    public ClubeService(Partida partida, Scanner scanner) {
        this.partida = partida;
        this.scanner = scanner;
    }

    public void menuClube() {
        int opcao;
        do {
            System.out.println("\n===== MENU CLUBES =====");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Remover");
            System.out.println("3 - Editar");
            System.out.println("4 - Listar");
            System.out.println("5 - Voltar");
            opcao = Validador.lerInteiro(scanner, "Escolha uma opção: ");
            switch (opcao) {
                case 1: cadastrarClube(); break;
                case 2: removerClube(); break;
                case 3: editarClube(); break;
                case 4: listarClubes(); break;
                case 5: break;
                default: System.out.println("Opção inválida."); break;
            }
        } while (opcao != 5);
    }

    public void cadastrarClube() {
        if (partida.getClubes().size() >= 40) {
            System.out.println("O limite de 40 clubes foi atingido.");
            return;
        }
        String nome = Validador.lerTexto(scanner, "Nome do clube: ");
        if (nomeExiste(nome, null)) {
            System.out.println("Já existe um clube com esse nome.");
            return;
        }
        double valor = Validador.lerPositivo(scanner, "Valor de aquisição: R$ ");
        partida.adicionarClube(new Clube(nome, valor));
        System.out.println("Clube cadastrado com sucesso.");
    }

    public void removerClube() {
        listarClubes();
        if (partida.getClubes().isEmpty()) return;
        int indice = Validador.lerInteiro(scanner, "Número do clube que deseja remover: ");
        if (indice < 1 || indice > partida.getClubes().size()) {
            System.out.println("Clube inválido.");
            return;
        }
        Clube clube = partida.getClubes().get(indice - 1);
        Jogador dono = clube.getProprietario();
        partida.removerClube(clube);
        System.out.println(dono == null
                ? "Clube removido do cadastro."
                : "Clube removido e desvinculado de " + dono.getNome() + ".");
    }

    public void editarClube() {
        listarClubes();
        if (partida.getClubes().isEmpty()) return;
        int indice = Validador.lerInteiro(scanner, "Número do clube que deseja editar: ");
        if (indice < 1 || indice > partida.getClubes().size()) {
            System.out.println("Clube inválido.");
            return;
        }
        Clube clube = partida.getClubes().get(indice - 1);
        String nome = Validador.lerTexto(scanner, "Novo nome: ");
        if (nomeExiste(nome, clube)) {
            System.out.println("Já existe outro clube com esse nome.");
            return;
        }
        double valor = Validador.lerPositivo(scanner, "Novo valor de aquisição: R$ ");
        double taxa = Validador.lerPositivo(scanner, "Nova taxa de mando base: R$ ");
        clube.setNome(nome);
        clube.setValor(valor);
        clube.setTaxa(taxa);
        System.out.println("Clube editado com sucesso.");
    }

    private boolean nomeExiste(String nome, Clube ignorado) {
        for (Clube clube : partida.getClubes()) {
            if (clube != ignorado && clube.getNome().equalsIgnoreCase(nome)) return true;
        }
        return false;
    }

    public void listarClubes() {
        if (partida.getClubes().isEmpty()) {
            System.out.println("Não existem clubes cadastrados.");
            return;
        }
        System.out.println("\n--- CLUBES CADASTRADOS ---");
        for (int i = 0; i < partida.getClubes().size(); i++) {
            Clube clube = partida.getClubes().get(i);
            String proprietario = clube.getProprietario() == null
                    ? "Banco" : clube.getProprietario().getNome();
            System.out.println((i + 1) + " - " + clube.getNome()
                    + " | Valor: " + Formatador.moeda(clube.getValor())
                    + " | Taxa base: " + Formatador.moeda(clube.getTaxa())
                    + " | Proprietário: " + proprietario);
        }
    }
}

