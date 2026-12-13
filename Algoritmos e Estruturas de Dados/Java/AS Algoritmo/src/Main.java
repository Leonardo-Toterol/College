

import Config.Configuracoes;
import Config.Partida;

public class Main {

    public static void main(String[] args) {

        Partida partida = new Partida();

        Configuracoes configuracoes = new Configuracoes(partida);

        configuracoes.menuConfiguracoes();
    }
}
