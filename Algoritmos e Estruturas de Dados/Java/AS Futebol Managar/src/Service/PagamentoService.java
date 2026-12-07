package Service;

import Model.Jogador;
import Model.Clube;
import Model.Enums.StatusJogador;
import java.util.ArrayList;

public class PagamentoService {

    public boolean cobrar(Jogador devedor, Jogador credor, double valor) {

        if (devedor == null) {
            throw new IllegalArgumentException("O devedor não pode ser nulo.");
        }

        if (credor == devedor) {
            throw new IllegalArgumentException("O jogador não pode cobrar a si mesmo.");
        }

        if (valor < 0) {
            throw new IllegalArgumentException("O valor não pode ser negativo.");
        }

        if (!devedor.estaAtivo()) {
            return false;
        }

        // Se o jogador já possui saldo suficiente, realiza o pagamento.
        if (devedor.podePagar(valor)) {
            transferir(devedor, credor, valor);
            return true;
        }

        // Obtém uma cópia dos clubes do jogador.
        ArrayList<Clube> clubes = devedor.getClubes();

        // Ordena os clubes do menor para o maior valor original.
        for (int i = 0; i < clubes.size() - 1; i++) {

            int menorIndice = i;

            for (int j = i + 1; j < clubes.size(); j++) {

                if (clubes.get(j).getValorAquisicao()
                        < clubes.get(menorIndice).getValorAquisicao()) {

                    menorIndice = j;
                }
            }

            Clube temporario = clubes.get(i);
            clubes.set(i, clubes.get(menorIndice));
            clubes.set(menorIndice, temporario);
        }

        // Vende clubes até conseguir pagar a dívida.
        for (Clube clube : clubes) {

            if (devedor.podePagar(valor)) {
                break;
            }

            double valorVenda = clube.getValorAquisicao() * 0.5;

            devedor.adicionarSaldo(valorVenda);
            devedor.removerClube(clube);

            clube.setProprietario(null);
            clube.resetarMultiplicador();
        }

        // Verifica novamente se o jogador conseguiu pagar.
        if (devedor.podePagar(valor)) {
            transferir(devedor, credor, valor);
            return true;
        }

        // Não conseguiu pagar nem depois de vender todos os clubes.
        // O credor recebe todo o saldo restante.
        double saldoRestante = devedor.getSaldo();

        if (credor != null && saldoRestante > 0) {
            credor.adicionarSaldo(saldoRestante);
        }

        if (saldoRestante > 0) {
            devedor.retirarSaldo(saldoRestante);
        }

        devedor.setStatus(StatusJogador.ELIMINADO);

        return false;
    }

    private void transferir(Jogador devedor, Jogador credor, double valor) {

        devedor.retirarSaldo(valor);

        // Credor null representa o banco.
        if (credor != null) {
            credor.adicionarSaldo(valor);
        }
    }
}
