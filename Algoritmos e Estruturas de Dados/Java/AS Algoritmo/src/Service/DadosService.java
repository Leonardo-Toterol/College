package Service;

import java.util.Random;

public class DadosService {

    private Random random;
    private int[] dadosManuais;

    public DadosService() {
        this.random = new Random();
    }

    public DadosService(long semente) {
        this.random = new Random(semente);
    }

    public void definirDadosManuais(int dado1, int dado2) {
        if (dado1 < 1 || dado1 > 6 || dado2 < 1 || dado2 > 6) {
            throw new IllegalArgumentException("Os dados devem ter valores entre 1 e 6.");
        }

        dadosManuais = new int[]{dado1, dado2};
    }

    public int[] lancarDados() {

        if (dadosManuais != null) {
            int[] resultado = dadosManuais;
            dadosManuais = null;
            return resultado;
        }

        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;

        return new int[]{dado1, dado2};
    }
}
