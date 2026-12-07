package Service;

import Estruturas.Tabuleiro;
import Model.Clube;
import Model.Enums.TipoCasa;

import java.util.ArrayList;

public class TabuleiroService {

    private static final int QUANTIDADE_ESPECIAIS = 4;


    public Tabuleiro montarTabuleiro(ClubeService clubeService) {

        if (!clubeService.quantidadeMinimaAtingida()) {
            throw new IllegalStateException(
                    "São necessários pelo menos 10 clubes."
            );
        }

        ArrayList<Clube> clubes = clubeService.listarClubes();

        int totalCasas = clubes.size() + 4;

        TipoCasa[] tipos = new TipoCasa[totalCasas];

        TipoCasa[] tiposEspeciais = {
                TipoCasa.INICIO,
                TipoCasa.SORTE_REVES,
                TipoCasa.FOLHA_SALARIAL,
                TipoCasa.PREMIACAO_TITULOS
        };

        String[] nomesEspeciais = {
                "Início",
                "Sorte/Revés",
                "Folha Salarial",
                "Premiação de Títulos"
        };

        String[] nomes = new String[totalCasas];

        for (int k = 0; k < 4; k++) {

            int posicao = (int) Math.round(
                    (double) k * totalCasas / 4
            );

            tipos[posicao] = tiposEspeciais[k];
            nomes[posicao] = nomesEspeciais[k];
        }

        Tabuleiro tabuleiro = new Tabuleiro();

        int indiceClube = 0;

        for (int i = 0; i < totalCasas; i++) {

            if (tipos[i] != null) {

                tabuleiro.adicionarCasa(
                        tipos[i],
                        nomes[i]
                );

            } else {

                tabuleiro.adicionarClube(
                        clubes.get(indiceClube)
                );

                indiceClube++;
            }
        }

        return tabuleiro;
    }
}


