package Service;

import Config.Partida;
import Modelo.Clube;
import Modelo.Jogador;
import Utilitarios.Formatador;

import java.util.ArrayList;

public class RelatorioService {
    private Partida partida;

    public RelatorioService(Partida partida) {
        this.partida = partida;
    }

    public double calcularPatrimonio(Jogador jogador) {
        double patrimonio = jogador.getDinheiro();
        for (Clube clube : jogador.getClubesJogador()) patrimonio += clube.getValor();
        return patrimonio;
    }

    private boolean vemAntes(Jogador a, Jogador b) {
        if (a.isAtivo() != b.isAtivo()) return a.isAtivo();
        if (!a.isAtivo()) return a.getOrdemEliminacao() > b.getOrdemEliminacao();

        double patrimonioA = calcularPatrimonio(a);
        double patrimonioB = calcularPatrimonio(b);
        if (patrimonioA != patrimonioB) return patrimonioA > patrimonioB;
        return a.getDinheiro() > b.getDinheiro();
    }

    public ArrayList<Jogador> ordenarPorPatrimonio() {
        ArrayList<Jogador> classificacao = new ArrayList<>(partida.getJogadores());
        for (int i = 0; i < classificacao.size() - 1; i++) {
            for (int j = 0; j < classificacao.size() - 1 - i; j++) {
                if (!vemAntes(classificacao.get(j), classificacao.get(j + 1))) {
                    Jogador auxiliar = classificacao.get(j);
                    classificacao.set(j, classificacao.get(j + 1));
                    classificacao.set(j + 1, auxiliar);
                }
            }
        }
        return classificacao;
    }

    public void exibirMaiorTaxaMando() {
        if (partida.getClubeMaiorTaxa().isEmpty()) {
            System.out.println("Nenhuma taxa de mando foi cobrada.");
        } else {
            System.out.println("Clube com a maior taxa de mando: "
                    + partida.getClubeMaiorTaxa() + " | "
                    + Formatador.moeda(partida.getMaiorTaxaMando()));
        }
    }

    public void exibirClassificacao() {
        ArrayList<Jogador> classificacao = ordenarPorPatrimonio();
        System.out.println("\n--- CLASSIFICAÇÃO FINAL ---");
        int posicao = 1;
        for (Jogador jogador : classificacao) {
            System.out.println(posicao + "º lugar: " + jogador.getNome()
                    + " | Status: " + (jogador.isAtivo() ? "ativo" : "eliminado")
                    + " | Patrimônio: " + Formatador.moeda(calcularPatrimonio(jogador))
                    + " | Saldo: " + Formatador.moeda(jogador.getDinheiro())
                    + " | Temporadas: " + jogador.getRodada()
                    + " | Quantidade de clubes: " + jogador.getClubesJogador().size());
            for (Clube clube : jogador.getClubesJogador()) {
                System.out.println("- " + clube.getNome()
                        + " | Valor original: " + Formatador.moeda(clube.getValor()));
            }
            posicao++;
        }
    }

    public void exibirJogadorQueMaisArrecadou() {
        Jogador maior = null;
        for (Jogador jogador : partida.getJogadores()) {
            if (maior == null || jogador.getTotalArrecadado() > maior.getTotalArrecadado()) {
                maior = jogador;
            }
        }
        if (maior == null || maior.getTotalArrecadado() == 0) {
            System.out.println("Nenhum jogador arrecadou taxas de mando.");
        } else {
            System.out.println("Jogador que mais arrecadou em taxas: " + maior.getNome()
                    + " | Total: " + Formatador.moeda(maior.getTotalArrecadado()));
        }
    }

    public void exibirHistorico() {
        System.out.println("\n===== HISTÓRICO DA PARTIDA =====");
        partida.getHistorico().exibir();
    }

    public void exibirCampeao() {
        ArrayList<Jogador> classificacao = ordenarPorPatrimonio();
        if (classificacao.isEmpty()) return;

        Jogador campeao = classificacao.get(0);
        System.out.println("\n===== CAMPEÃO DA PARTIDA =====");
        System.out.println("Campeão: " + campeao.getNome());
        System.out.println("Patrimônio: " + Formatador.moeda(calcularPatrimonio(campeao))
                + " | Saldo: " + Formatador.moeda(campeao.getDinheiro()));
    }

    public void exibirRelatorioFinal() {
        System.out.println("\n========== RELATÓRIO FINAL ==========");
        exibirCampeao();
        exibirClassificacao();
        exibirMaiorTaxaMando();
        exibirJogadorQueMaisArrecadou();
        exibirHistorico();
        System.out.println("\n========== FIM DA PARTIDA ==========");
    }
}

