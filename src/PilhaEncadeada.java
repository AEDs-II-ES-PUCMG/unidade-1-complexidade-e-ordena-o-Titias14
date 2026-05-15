public class PilhaEncadeada<T>{

    // Topo da pilha
    private No<T> topo;

    // Insere no topo
    public void empilhar(T valor){

        No<T> novo = new No<>(valor);

        novo.prox = topo;

        topo = novo;
    }

    // Remove topo
    public T desempilhar(){

        T valor = topo.valor;

        topo = topo.prox;

        return valor;
    }
}