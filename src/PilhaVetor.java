public class PilhaVetor<T>
implements IPilha<T>{

    private T[] pilha;

    // Índice topo
    private int topo;

    public PilhaVetor(int tamanho){

        pilha = (T[]) new Object[tamanho];

        topo = -1;
    }

    // Insere no topo
    public void empilhar(T elemento){

        pilha[++topo] = elemento;
    }

    // Remove topo
    public T desempilhar(){

        return pilha[topo--];
    }

    // Retorna topo
    public T topo(){

        return pilha[topo];
    }

    // Verifica vazia
    public boolean estaVazia(){

        return topo == -1;
    }
}