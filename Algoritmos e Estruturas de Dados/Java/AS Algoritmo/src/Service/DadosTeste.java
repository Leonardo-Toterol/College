package Service;

import Config.Partida;
import Modelo.Jogador;
import Modelo.Clube;
import Modelo.Carta;
import Enum.TipoCarta;

public class DadosTeste {
    private Partida partida;

    public DadosTeste(Partida partida) {
        this.partida = partida;
    }

    public void carregarJogadores() {
        partida.adicionarJogador(new Jogador("Leonardo", partida.getSaldoInicial()));
        partida.adicionarJogador(new Jogador("Pedro", partida.getSaldoInicial()));
        partida.adicionarJogador(new Jogador("Lucas", partida.getSaldoInicial()));
        partida.adicionarJogador(new Jogador("Gabriel", partida.getSaldoInicial()));
    }

    public void carregarClubes() {
        partida.adicionarClube(new Clube("Juventude", 100000));
        partida.adicionarClube(new Clube("Vitória", 150000));
        partida.adicionarClube(new Clube("Bahia", 200000));
        partida.adicionarClube(new Clube("Vasco", 250000));
        partida.adicionarClube(new Clube("Santos", 300000));
        partida.adicionarClube(new Clube("São Paulo", 350000));
        partida.adicionarClube(new Clube("Internacional", 400000));
        partida.adicionarClube(new Clube("Grêmio", 450000));
        partida.adicionarClube(new Clube("Palmeiras", 500000));
        partida.adicionarClube(new Clube("Flamengo", 600000));
    }

    public void carregarCartas() {
        partida.adicionarCarta(new Carta("Nova negociação de patrocínio", 50000, 0, TipoCarta.RECEBER));
        partida.adicionarCarta(new Carta("Vitória importante: avance 3 casas", 0, 3, TipoCarta.AVANCAR));
        partida.adicionarCarta(new Carta("Avance até o Início e receba patrocínio", 0, 0, TipoCarta.AVANCAR_ATE_INICIO));
        partida.adicionarCarta(new Carta("Todos pagam R$ 10.000 a você", 10000, 0, TipoCarta.RECEBER_DE_JOGADOR));
        partida.adicionarCarta(new Carta("Bônus por conquistar um título", 75000, 0, TipoCarta.RECEBER));
        partida.adicionarCarta(new Carta("Direitos de transmissão", 30000, 0, TipoCarta.RECEBER));
        partida.adicionarCarta(new Carta("Multa da federação", 30000, 0, TipoCarta.PAGAR));
        partida.adicionarCarta(new Carta("Pague R$ 10.000 a cada outro jogador", 10000, 0, TipoCarta.PAGAR_PARA_JOGADOR));
        partida.adicionarCarta(new Carta("Perda por problemas financeiros: 5% do patrimônio", 0.05, 0, TipoCarta.PAGAR_PERCENTUAL_PATRIMONIO));
        partida.adicionarCarta(new Carta("Derrota inesperada: volte 6 casas", 0, 6, TipoCarta.RETROCEDER));
        partida.adicionarCarta(new Carta("Contratação malsucedida", 40000, 0, TipoCarta.PAGAR));
        partida.adicionarCarta(new Carta("Multa disciplinar", 25000, 0, TipoCarta.PAGAR));
    }

    public boolean carregarDados() {
        if (!partida.getJogadores().isEmpty()
                || !partida.getClubes().isEmpty()
                || !partida.getCartas().isEmpty()) {
            System.out.println("A partida já possui dados cadastrados.");
            return false;
        }
        carregarJogadores();
        carregarClubes();
        carregarCartas();
        return true;
    }
}

