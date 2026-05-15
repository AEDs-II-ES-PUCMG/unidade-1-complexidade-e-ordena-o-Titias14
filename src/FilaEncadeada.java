public class FilaEncadeada<T>{

    // Primeiro elemento
    private No<T> inicio;

    // Último elemento
    private No<T> fim;

    // Adiciona no final
    public void enfileirar(T valor){

        No<T> novo = new No<>(valor);

        // Liga último ao novo
        if(fim != null){
            fim.prox = novo;
        }

        // Atualiza fim
        fim = novo;

        // Se fila vazia
        if(inicio == null){
            inicio = novo;
        }
    }

    // Remove início
    public T desenfileirar(){

        T valor = inicio.valor;

        inicio = inicio.prox;

        // Se ficou vazia
        if(inicio == null){
            fim = null;
        }

        return valor;
    }
}