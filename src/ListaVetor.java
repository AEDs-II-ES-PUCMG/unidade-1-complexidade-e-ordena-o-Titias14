public class ListaVetor<T>{

    private T[] lista;

    // Quantidade elementos
    private int tamanho;

    public ListaVetor(int capacidade){

        lista =
        (T[]) new Object[capacidade];

        tamanho = 0;
    }

    // Adiciona final
    public void adicionar(T elemento){

        lista[tamanho++] = elemento;
    }

    // Busca por índice
    public T buscar(int indice){

        return lista[indice];
    }

    // Remove último
    public void remover(){

        tamanho--;
    }
}