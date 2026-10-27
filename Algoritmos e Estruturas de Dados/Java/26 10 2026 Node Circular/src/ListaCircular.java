public class ListaCircular <T> {

    private Node<T> ultimo;
    private int tamanho;

    public ListaCircular(){
        this.ultimo = null;
        this.tamanho = 0;
    }

    public void inserirNoFim(T valor){

        Node<T> novo = new Node<>(valor);

        if (ultimo == null){
            ultimo = novo;
            ultimo.setProximo(ultimo);
        }
        else {
            novo.setProximo(ultimo.getProximo());
            ultimo.setProximo(novo);
            ultimo = novo;
        }
        tamanho ++;
    }

    public T removerNoInicio(){

        if (ultimo == null){
            return null;
        }

        Node<T> inicio = ultimo.getProximo();
        T valor = inicio.getValor();

        if (inicio == null){
            ultimo = null;
        }
        else {
            ultimo.setProximo(inicio.getProximo());
        }
        tamanho --;
        return valor;
    }

    public void imprimir(){

        if (ultimo == null){
            return;
        }

        Node<T> atual = ultimo.getProximo();

        do {
            System.out.println(atual.getValor() + " ");
            atual = atual.getProximo();
        } while (atual != ultimo.getProximo());
        System.out.println();
    }

    public void imprimirNode(T valor){

        Node<T> atual = ultimo.getProximo();

        boolean found = false;

        while (atual != ultimo){
            if (atual.getValor() == valor){
                System.out.println(valor);
                found = true;
                break;
            }
            atual = atual.getProximo();
        }
        if (!found) {
            System.out.println(valor + " Não encontrado");
        }
    }
}
