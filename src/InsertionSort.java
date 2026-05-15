import java.util.Arrays;

public class InsertionSort<T extends Comparable<T>>
implements IOrdenador<T>{

    private int comparacoes;
    private int movimentacoes;
    private double tempoOrdenacao;
    private double inicio;

    private double nanoToMilli = 1.0/1_000_000;

    @Override
    public int getComparacoes() {
        return comparacoes;
    }

    @Override
    public int getMovimentacoes() {
        return movimentacoes;
    }

    @Override
    public double getTempoOrdenacao() {
        return tempoOrdenacao;
    }

    private void iniciar(){
        comparacoes = 0;
        movimentacoes = 0;
        inicio = System.nanoTime();
    }

    private void terminar(){
        tempoOrdenacao =
        (System.nanoTime() - inicio) * nanoToMilli;
    }

    @Override
    public T[] ordenar(T[] dados) {

        T[] dadosOrdenados =
        Arrays.copyOf(dados, dados.length);

        int tamanho = dadosOrdenados.length;

        iniciar();

        // Começa da posição 1
        for(int i = 1; i < tamanho; i++){

            // Elemento atual
            T temp = dadosOrdenados[i];

            int j = i - 1;

            // Move maiores para direita
            while(j >= 0 &&
            dadosOrdenados[j].compareTo(temp) > 0){

                dadosOrdenados[j+1] =
                dadosOrdenados[j];

                j--;

                comparacoes++;
                movimentacoes++;
            }

            // Insere posição correta
            dadosOrdenados[j+1] = temp;
        }

        terminar();

        return dadosOrdenados;
    }
}