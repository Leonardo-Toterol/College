package Service;

import Config.Partida;
import Modelo.Jogador;
import Modelo.Clube;
import Utilitarios.Formatador;

public class FinanceiroService {
    private Partida partida;

    public FinanceiroService(Partida partida) {
        this.partida = partida;
    }

    private double moeda(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }

    public boolean cobrar(Jogador devedor, double valor, Jogador credor) {
        valor = moeda(valor);
        if (!devedor.isAtivo()) return false;
        if (valor <= 0) return true;

        double recursos = moeda(devedor.getDinheiro());
        if (recursos < valor) {
            while (recursos < valor && !devedor.getClubesJogador().isEmpty()) {
                Clube menor = devedor.getClubesJogador().get(0);
                for (Clube clube : devedor.getClubesJogador()) {
                    if (clube.getValor() < menor.getValor()) menor = clube;
                }

                double venda = moeda(menor.getValor() * 0.50);
                devedor.removerClube(menor);
                menor.setProprietario(null);
                menor.setMultiplicadorPreço(1.0);
                recursos = moeda(recursos + venda);

                System.out.println("Venda forçada ao banco: " + menor.getNome()
                        + " por " + Formatador.moeda(venda));
                partida.registrarEfeito(devedor.getNome() + " vendeu " + menor.getNome()
                        + " ao banco por " + Formatador.moeda(venda));
            }
        }

        if (recursos >= valor) {
            devedor.setDinheiro(moeda(recursos - valor));
            if (credor != null && credor.isAtivo()) {
                credor.setDinheiro(moeda(credor.getDinheiro() + valor));
            }
            return true;
        }

        if (credor != null && credor.isAtivo()) {
            credor.setDinheiro(moeda(credor.getDinheiro() + recursos));
        }
        devedor.setDinheiro(0);
        System.out.println(devedor.getNome() + " declarou falência.");
        System.out.println("Os clubes restantes voltaram ao banco.");
        partida.registrarEfeito(devedor.getNome() + " faliu e foi eliminado");
        partida.eliminarJogador(devedor);
        return false;
    }

    public boolean comprarClube(Jogador jogador, Clube clube) {
        if (!jogador.isAtivo() || clube.getProprietario() != null) return false;
        if (!cobrar(jogador, clube.getValor(), null)) {
            System.out.println("Não foi possível comprar o clube.");
            partida.registrarEfeito("Compra de " + clube.getNome() + " não realizada");
            return false;
        }

        clube.setProprietario(jogador);
        clube.setMultiplicadorPreço(1.0);
        jogador.adicionarClube(clube);
        System.out.println(jogador.getNome() + " comprou o clube " + clube.getNome()
                + " por " + Formatador.moeda(clube.getValor()));
        partida.registrarEfeito("Comprou " + clube.getNome()
                + " por " + Formatador.moeda(clube.getValor()));
        return true;
    }

    public boolean cobrarTaxa(Jogador visitante, Clube clube) {
        Jogador proprietario = clube.getProprietario();
        if (proprietario == null || proprietario == visitante) return false;

        double multiplicador = clube.getMultiplicadorPreço();
        double valor = moeda(clube.getTaxa() * multiplicador);
        double saldoVisitanteAntes = visitante.getDinheiro();
        double saldoAntes = proprietario.getDinheiro();

        System.out.println("Proprietário: " + proprietario.getNome());
        System.out.println("Cálculo: " + Formatador.moeda(clube.getTaxa())
                + " x " + String.format(java.util.Locale.US, "%.1f", multiplicador)
                + " = " + Formatador.moeda(valor));

        boolean pagamento = cobrar(visitante, valor, proprietario);
        double valorRecebido = moeda(proprietario.getDinheiro() - saldoAntes);
        double valorDebitado = moeda(saldoVisitanteAntes - visitante.getDinheiro());

        proprietario.setTotalArrecadado(proprietario.getTotalArrecadado() + valorRecebido);
        partida.registrarTaxaMando(clube, valor);
        partida.registrarEfeito(visitante.getNome() + " pagou "
                + Formatador.moeda(valorRecebido) + " de taxa para "
                + proprietario.getNome() + " pelo clube " + clube.getNome());

        if (clube.getMultiplicadorPreço() < 2.0) {
            clube.setMultiplicadorPreço(Math.min(2.0,
                    Math.round((clube.getMultiplicadorPreço() + 0.1) * 10.0) / 10.0));
        }
        System.out.println("Débito do visitante: " + Formatador.moeda(valorDebitado));
        System.out.println("Taxa cobrada: " + Formatador.moeda(valor));
        System.out.println("Crédito do proprietário: " + Formatador.moeda(valorRecebido));
        return pagamento;
    }

    public boolean pagarFolhaSalarial(Jogador jogador) {
        if (jogador.getClubesJogador().isEmpty()) {
            System.out.println("O jogador não possui clubes. Nenhuma folha salarial será cobrada.");
            partida.registrarEfeito("Isento de folha salarial por não possuir clubes");
            return true;
        }
        double total = 0;
        for (Clube clube : jogador.getClubesJogador()) total += clube.getValor() * 0.01;
        total = moeda(total);
        System.out.println("Folha salarial: " + Formatador.moeda(total));
        partida.registrarEfeito("Folha salarial: " + Formatador.moeda(total));
        return cobrar(jogador, total, null);
    }

    public void receberPremiacao(Jogador jogador) {
        if (jogador.getClubesJogador().isEmpty()) {
            System.out.println("O jogador não possui clubes. Nenhuma premiação será recebida.");
            partida.registrarEfeito("Sem premiação por não possuir clubes");
            return;
        }
        double total = 0;
        for (Clube clube : jogador.getClubesJogador()) total += clube.getValor() * 0.02;
        total = moeda(total);
        jogador.setDinheiro(moeda(jogador.getDinheiro() + total));
        System.out.println("Premiação recebida: " + Formatador.moeda(total));
        partida.registrarEfeito("Premiação recebida: " + Formatador.moeda(total));
    }

    public void receberPatrocinio(Jogador jogador) {
        double valor = partida.getPatrocinioPorVolta();
        jogador.setDinheiro(moeda(jogador.getDinheiro() + valor));
        jogador.setRodada(jogador.getRodada() + 1);
        System.out.println(jogador.getNome() + " completou uma temporada.");
        System.out.println("Patrocínio recebido: " + Formatador.moeda(valor));
        partida.registrarEfeito("Completou temporada e recebeu "
                + Formatador.moeda(valor) + " de patrocínio");
    }

    public boolean transferirDinheiro(Jogador origem, Jogador destino, double valor) {
        return cobrar(origem, valor, destino);
    }
}



