package ordenacao;

public class Main {
    public static void main(String[] args) {
        int[] v1 = {4, 2, 7, 1, 3, 5, 2, 6, 1, 4};
        int[] v2 = {4, 2, 7, 1, 3, 5, 2, 6, 1, 4};

        // Linear
        int[] resultadoLinear = CountingSort.ordenar(v1);
        System.out.print("Counting Sort: ");
        for (int v : resultadoLinear) System.out.print(v + " ");

        // Recursivo
        MergeSort.ordenar(v2, 0, v2.length - 1);
        System.out.print("\nMerge Sort:    ");
        for (int v : v2) System.out.print(v + " ");
    }
}