public class ListaDupla<T>{

    private NoDuplo<T> inicio;

    // Adiciona no final
    public void adicionar(T valor){

        NoDuplo<T> novo =
        new NoDuplo<>(valor);

        // Lista vazia
        if(inicio == null){

            inicio = novo;
            return;
        }

        // Percorre lista
        NoDuplo<T> atual = inicio;

        while(atual.prox != null){

            atual = atual.prox;
        }

        // Liga próximo
        atual.prox = novo;

        // Liga anterior
        novo.ant = atual;
    }
}