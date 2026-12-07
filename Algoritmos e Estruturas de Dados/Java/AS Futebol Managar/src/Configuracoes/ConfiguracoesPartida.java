package Configuracoes;

public class ConfiguracoesPartida {

    private double saldoInicial;
    private double patrocinioPorVolta;
    private int maxRodadas;
    private int capacidadeHistorico;
    private boolean modoTeste;
    private Long sementeAleatoria;

    public ConfiguracoesPartida() {
        this.saldoInicial = 1_000_000.00;
        this.patrocinioPorVolta = 100_000.00;
        this.maxRodadas = 60;
        this.capacidadeHistorico = 10;
        this.modoTeste = false;
        this.sementeAleatoria = null;
    }

    public double getSaldoInicial() {
        return saldoInicial;
    }

    public void setSaldoInicial(double saldoInicial) {
        if (saldoInicial <= 0) {
            throw new IllegalArgumentException(
                    "O saldo inicial deve ser positivo."
            );
        }

        this.saldoInicial = saldoInicial;
    }

    public double getPatrocinioPorVolta() {
        return patrocinioPorVolta;
    }

    public void setPatrocinioPorVolta(double patrocinioPorVolta) {
        if (patrocinioPorVolta < 0) {
            throw new IllegalArgumentException(
                    "O patrocínio não pode ser negativo."
            );
        }

        this.patrocinioPorVolta = patrocinioPorVolta;
    }

    public int getMaxRodadas() {
        return maxRodadas;
    }

    public void setMaxRodadas(int maxRodadas) {
        if (maxRodadas <= 0) {
            throw new IllegalArgumentException(
                    "O máximo de rodadas deve ser positivo."
            );
        }

        this.maxRodadas = maxRodadas;
    }

    public int getCapacidadeHistorico() {
        return capacidadeHistorico;
    }

    public void setCapacidadeHistorico(int capacidadeHistorico) {
        if (capacidadeHistorico <= 0) {
            throw new IllegalArgumentException(
                    "A capacidade do histórico deve ser positiva."
            );
        }

        this.capacidadeHistorico = capacidadeHistorico;
    }

    public boolean isModoTeste() {
        return modoTeste;
    }

    public void setModoTeste(boolean modoTeste) {
        this.modoTeste = modoTeste;
    }

    public Long getSementeAleatoria() {
        return sementeAleatoria;
    }

    public void setSementeAleatoria(Long sementeAleatoria) {
        this.sementeAleatoria = sementeAleatoria;
    }
}

