package ordenacao;

public class MergeSort {

    public static void ordenar(int[] vetor, int inicio, int fim) {
        if (inicio >= fim) return; // caso base

        int meio = (inicio + fim) / 2;

        ordenar(vetor, inicio, meio);       // recursão esquerda
        ordenar(vetor, meio + 1, fim);      // recursão direita
        merge(vetor, inicio, meio, fim);    // combina as metades
    }

    private static void merge(int[] vetor, int inicio, int meio, int fim) {
        int[] temp = new int[fim - inicio + 1];
        int i = inicio, j = meio + 1, k = 0;

        while (i <= meio && j <= fim) {
            if (vetor[i] <= vetor[j])
                temp[k++] = vetor[i++];
            else
                temp[k++] = vetor[j++];
        }

        while (i <= meio) temp[k++] = vetor[i++];
        while (j <= fim)  temp[k++] = vetor[j++];

        for (int l = 0; l < temp.length; l++)
            vetor[inicio + l] = temp[l];
    }
}