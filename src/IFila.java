public interface IFila<T>{

    // Insere no final
    void enfileirar(T elemento);

    // Remove do início
    T desenfileirar();

    // Verifica se vazia
    boolean estaVazia();
}