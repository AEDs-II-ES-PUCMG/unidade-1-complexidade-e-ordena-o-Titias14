public interface IOrdenador<T>{

    // Método principal que ordena os dados
    public T[] ordenar(T[] dados);

    // Retorna quantidade de comparações
    public int getComparacoes();

    // Retorna quantidade de movimentações
    public int getMovimentacoes();

    // Retorna tempo da ordenação
    public double getTempoOrdenacao();
}