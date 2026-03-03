package ordenacao;

public class CountingSort {

    public static int[] ordenar(int[] vetor) {
        int max = vetor[0];
        for (int v : vetor)
            if (v > max) max = v;

        int[] count = new int[max + 1];
        for (int v : vetor)
            count[v]++;

        for (int i = 1; i <= max; i++)
            count[i] += count[i - 1];

        int[] output = new int[vetor.length];
        for (int i = vetor.length - 1; i >= 0; i--)
            output[--count[vetor[i]]] = vetor[i];

        return output;
    }
}