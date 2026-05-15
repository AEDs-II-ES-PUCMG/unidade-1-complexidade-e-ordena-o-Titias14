public interface IPilha<T> {

    // Empilha no topo
    void empilhar(T elemento);

    // Remove topo
    T desempilhar();

    // Retorna topo
    T topo();

    // Verifica vazia
    boolean estaVazia();
}