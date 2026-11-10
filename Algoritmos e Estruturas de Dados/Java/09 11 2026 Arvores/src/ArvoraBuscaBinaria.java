public class ArvoraBuscaBinaria {

    private No raiz;

    public ArvoraBuscaBinaria() {
        this.raiz = null;
    }

    public void inserir(int valor){

        raiz = inserirRecursivo(raiz, valor);

    }

    public No inserirRecursivo(No atual, int valor){

        if (atual == null){
            atual = new No(valor);
            return atual;
        }

        if (valor < atual.getDado()){
            atual.setEsquerdo(inserirRecursivo(atual.getEsquerdo(), valor));
        } else if (valor > atual.getDado()) {
            atual.setDireito(inserirRecursivo(atual.getDireito(), valor));
        }
        return atual;
    }

    public boolean buscar(int valor){

        return buscarRecursivo(raiz, valor);
    }

    public boolean buscarRecursivo(No atual, int valor){

        if (atual == null) return false;
        if (valor == atual.getDado()) return true;

        if (valor < atual.getDado()){
            return buscarRecursivo(atual.getEsquerdo(), valor);
        } else {
            return buscarRecursivo(atual.getDireito(), valor);
        }
    }

    public void remover(int valor){

        raiz = removerRecursivo(raiz, valor);
    }

    private No removerRecursivo(No atual, int valor) {

        if (atual == null) return raiz;
        if (valor < atual.getDado()) {

            atual.setEsquerdo(removerRecursivo(atual.getEsquerdo(), valor));

        } else if (valor > atual.getDado()) {

            atual.setDireito(removerRecursivo(atual.getDireito(), valor));

        } else {

            if (atual.getEsquerdo() == null && atual.getDireito() == null) {
                return null;

            } else if (atual.getEsquerdo() == null) {

                return atual.getDireito();

            } else if (atual.getDireito() == null) {

                return atual.getEsquerdo();

            } else {
                No sucessor = buscarMenor(atual.getDireito());
                atual.setDado(sucessor.getDado());
                atual.setDireito(removerRecursivo(atual.getDireito(), sucessor.getDado()));
            }
        }

        return atual;
    }

    private No buscarMenor(No atual){

        while (atual.getEsquerdo() != null){
            atual = atual.getEsquerdo();
        }
        return atual;
    }

    public void imprimirEmOrdem(){

        System.out.println("Em Ordem: ");
        imprimirEmOrdemRecursivo(raiz);
        System.out.println();
    }

    private void imprimirEmOrdemRecursivo(No no){

        if (no != null){
            imprimirEmOrdemRecursivo(no.getEsquerdo());
            System.out.print(no.getDado() + " ");
            imprimirEmOrdemRecursivo(no.getDireito());
        }
    }
}
