import java.util.Arrays;

public class BubbleSort<T extends Comparable<T>>
implements IOrdenador<T>{

    // Métricas do algoritmo
    private int comparacoes;
    private int movimentacoes;
    private double tempoOrdenacao;
    private double inicio;

    // Conversão nano -> mili
    private double nanoToMilli = 1.0/1_000_000;

    // Retorna comparações
    @Override
    public int getComparacoes() {
        return comparacoes;
    }

    // Retorna movimentações
    @Override
    public int getMovimentacoes() {
        return movimentacoes;
    }

    // Retorna tempo
    @Override
    public double getTempoOrdenacao() {
        return tempoOrdenacao;
    }

    // Inicializa métricas
    private void iniciar(){
        comparacoes = 0;
        movimentacoes = 0;
        inicio = System.nanoTime();
    }

    // Finaliza tempo
    private void terminar(){
        tempoOrdenacao =
        (System.nanoTime() - inicio) * nanoToMilli;
    }

    // Troca elementos de posição
    private void swap(int x, int y, T[] vetor) {

        T temp = vetor[x];
        vetor[x] = vetor[y];
        vetor[y] = temp;

        movimentacoes += 3;
    }

    @Override
    public T[] ordenar(T[] dados) {

        // Cria cópia do vetor original
        T[] dadosOrdenados =
        Arrays.copyOf(dados, dados.length);

        int tamanho = dadosOrdenados.length;

        iniciar();

        // Percorre do final para o início
        for (int i = tamanho - 1; i > 0; i--) {

            // Compara pares vizinhos
            for (int j = 0; j < i; j++) {

                comparacoes++;

                // Se atual > próximo → troca
                if(dadosOrdenados[j]
                .compareTo(dadosOrdenados[j+1]) > 0){

                    swap(j, j+1, dadosOrdenados);
                }
            }
        }

        terminar();

        return dadosOrdenados;
    }
}