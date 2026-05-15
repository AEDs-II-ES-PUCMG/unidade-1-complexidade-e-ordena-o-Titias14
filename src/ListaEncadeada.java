public class ListaEncadeada<T>{

    private No<T> inicio;

    // Adiciona no final
    public void adicionar(T valor){

        No<T> novo = new No<>(valor);

        // Se lista vazia
        if(inicio == null){

            inicio = novo;
            return;
        }

        // Percorre lista
        No<T> atual = inicio;

        while(atual.prox != null){

            atual = atual.prox;
        }

        // Liga último ao novo
        atual.prox = novo;
    }
}