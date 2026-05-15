public class FilaVetor<T>
implements IFila<T>{

    private T[] fila;

    // Início da fila
    private int inicio;

    // Final da fila
    private int fim;

    public FilaVetor(int tamanho){

        fila = (T[]) new Object[tamanho];

        inicio = 0;
        fim = -1;
    }

    // Adiciona no fim
    public void enfileirar(T elemento){

        fila[++fim] = elemento;
    }

    // Remove do início
    public T desenfileirar(){

        return fila[inicio++];
    }

    // Verifica vazia
    public boolean estaVazia(){

        return inicio > fim;
    }
}