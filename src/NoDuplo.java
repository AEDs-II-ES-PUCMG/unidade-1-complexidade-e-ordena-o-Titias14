public class NoDuplo<T>{

    // Valor armazenado
    T valor;

    // Próximo nó
    NoDuplo<T> prox;

    // Nó anterior
    NoDuplo<T> ant;

    public NoDuplo(T valor){

        this.valor = valor;
    }
}