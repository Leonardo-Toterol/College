package Service;

import Estruturas.Baralho;
import Model.Carta;
import Model.Enums.TipoCarta;
import Configuracoes.ConfiguracoesPartida;
import java.util.Random;

public class BaralhoService {

    private Random aleatorio;

    public BaralhoService(ConfiguracoesPartida configuracoes) {

        if (configuracoes.getSementeAleatoria() != null) {
            aleatorio = new Random(
                    configuracoes.getSementeAleatoria()
            );
        } else {
            aleatorio = new Random();
        }
    }

    // Embaralha uma pilha utilizando Fisher-Yates.
    public void embaralhar(Baralho baralho) {

        int quantidade = baralho.getQuantidade();

        Carta[] cartas = new Carta[quantidade];

        // Retira todas as cartas da pilha.
        for (int i = 0; i < quantidade; i++) {
            cartas[i] = baralho.pop();
        }

        // Algoritmo Fisher-Yates.
        for (int i = quantidade - 1; i > 0; i--) {

            int indiceAleatorio = aleatorio.nextInt(i + 1);

            Carta temporaria = cartas[i];

            cartas[i] = cartas[indiceAleatorio];
            cartas[indiceAleatorio] = temporaria;
        }

        // Devolve as cartas embaralhadas à pilha.
        for (int i = 0; i < quantidade; i++) {
            baralho.push(cartas[i]);
        }
    }

    // Retira uma carta e envia para o descarte.
    public Carta retirarCarta(
            Baralho principal,
            Baralho descarte
    ) {

        if (principal.isEmpty()) {

            if (descarte.isEmpty()) {
                return null;
            }

            reabastecer(principal, descarte);
        }

        Carta carta = principal.pop();

        descarte.push(carta);

        return carta;
    }

    // Transfere o descarte para o baralho principal.
    public void reabastecer(
            Baralho principal,
            Baralho descarte
    ) {

        if (!principal.isEmpty()) {
            throw new IllegalStateException(
                    "O baralho principal ainda possui cartas."
            );
        }

        if (descarte.isEmpty()) {
            return;
        }

        while (!descarte.isEmpty()) {
            principal.push(descarte.pop());
        }

        embaralhar(principal);
    }

    public int sortearDado() {
        return aleatorio.nextInt(6) + 1;
    }

    public void cadastrarCartasIniciais(Baralho baralho) {
        if (baralho == null) {
            throw new IllegalArgumentException("O baralho não pode ser nulo.");
        }

        if (baralho.getQuantidade() != 0) {
            throw new IllegalStateException("O baralho já possui cartas.");
        }

        if (baralho.getCapacidade() < 12) {
            throw new IllegalStateException("O baralho precisa ter capacidade para 12 cartas.");
        }

        Carta[] cartas = {
                new Carta(1, "Receba R$ 50.000 por nova negociação de patrocínio",
                        TipoCarta.RECEBER_DINHEIRO, 50000, 0),

                new Carta(2, "Avance 3 casas após uma vitória importante",
                        TipoCarta.AVANCAR, 0, 3),

                new Carta(3, "Avance até o Início e receba o patrocínio",
                        TipoCarta.AVANCAR_ATE_INICIO, 0, 0),

                new Carta(4, "Todos os outros jogadores pagam R$ 10.000 a você",
                        TipoCarta.RECEBER_DOS_JOGADORES, 10000, 0),

                new Carta(5, "Receba R$ 75.000 por conquistar um título",
                        TipoCarta.RECEBER_DINHEIRO, 75000, 0),

                new Carta(6, "Receba R$ 30.000 por direitos de transmissão",
                        TipoCarta.RECEBER_DINHEIRO, 30000, 0),

                new Carta(7, "Pague R$ 30.000 ao banco por multa da federação",
                        TipoCarta.PAGAR_BANCO, 30000, 0),

                new Carta(8, "Pague R$ 10.000 a cada um dos outros jogadores",
                        TipoCarta.PAGAR_AOS_JOGADORES, 10000, 0),

                new Carta(9, "Pague R$ 25.000 por uma penalidade administrativa",
                        TipoCarta.PAGAR_BANCO, 25000, 0),

                new Carta(10, "Volte 3 casas após uma derrota inesperada",
                        TipoCarta.RETROCEDER, 0, 3),

                new Carta(11, "Pague R$ 40.000 por uma contratação malsucedida",
                        TipoCarta.PAGAR_BANCO, 40000, 0),

                new Carta(12, "Perca 5% do seu patrimônio por problemas financeiros",
                        TipoCarta.PERDER_PATRIMONIO_PERCENTUAL, 5, 0)
        };

        for (Carta carta : cartas) {
            baralho.push(carta);
        }

        embaralhar(baralho);
    }
}

