package Service;

import Config.Partida;
import Base.Casa;
import Base.Tabuleiro;
import Enum.TipoCasa;
import Modelo.Clube;
import Modelo.Jogador;

public class CasaService {

    private Partida partida;

    public CasaService(Partida partida) {
        this.partida = partida;
    }

    public void montarTabuleiro() {

        int quantidadeClubes = partida.getClubes().size();

        TipoCasa[] especiais = {
                TipoCasa.INICIO,
                TipoCasa.SORTE_REVES,
                TipoCasa.FOLHA_SALARIAL,
                TipoCasa.PREMIACAO_TITULOS
        };

        int quantidadeEspeciais = especiais.length;
        int totalCasas = quantidadeClubes + quantidadeEspeciais;

        int[] posicoesEspeciais = new int[quantidadeEspeciais];

        for (int i = 0; i < quantidadeEspeciais; i++) {
            posicoesEspeciais[i] = (int) (
                    i * (double) totalCasas / quantidadeEspeciais + 0.5
            );
        }

        Tabuleiro tabuleiro = new Tabuleiro();

        int indiceClube = 0;
        int indiceEspecial = 0;

        for (int i = 0; i < totalCasas; i++) {

            if (indiceEspecial < quantidadeEspeciais
                    && i == posicoesEspeciais[indiceEspecial]) {

                tabuleiro.adicionarCasa(
                        new Casa(especiais[indiceEspecial])
                );

                indiceEspecial++;

            } else {

                Clube clube = partida.getClubes().get(indiceClube);

                tabuleiro.adicionarCasa(new Casa(clube));

                indiceClube++;
            }
        }

        partida.setTabuleiro(tabuleiro);

        Casa inicio = tabuleiro.getCasaInicio();

        for (Jogador jogador : partida.getJogadores()) {
            jogador.setCasaAtual(inicio);
        }
    }
}
