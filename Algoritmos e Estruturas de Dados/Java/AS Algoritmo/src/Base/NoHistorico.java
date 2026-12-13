package Base;

public class NoHistorico {

    private String registro;
    private NoHistorico proximo;

    public NoHistorico(String registro) {
        this.registro = registro;
        this.proximo = null;
    }


    public void setProximo(NoHistorico proximo) {
        this.proximo = proximo;
    }

    public String getRegistro() {
        return registro;
    }

    public NoHistorico getProximo() {
        return proximo;
    }
}
