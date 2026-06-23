// MergeSort.java
// Implementação manual do algoritmo MergeSort
// Usado para ordenar a tabela de tags alfabeticamente
// NÃO usa nenhum método pronto da linguagem Java
public class MergeSort {

    // Método público que inicia a ordenação
    public static void ordenar(String[] array) {
        if (array == null || array.length <= 1) return;
        mergeSort(array, 0, array.length - 1);
    }

    // Divide o array ao meio recursivamente
    private static void mergeSort(String[] array, int inicio, int fim) {
        // Caso base: se só tem um elemento, já está "ordenado"
        if (inicio >= fim) return;

        int meio = (inicio + fim) / 2;

        mergeSort(array, inicio, meio);      // ordena metade esquerda
        mergeSort(array, meio + 1, fim);     // ordena metade direita
        mesclar(array, inicio, meio, fim);   // junta as duas metades ordenadas
    }

    // Mescla duas metades já ordenadas em uma sequência ordenada
    private static void mesclar(String[] array, int inicio, int meio, int fim) {
        int tamanhoEsq = meio - inicio + 1;
        int tamanhoDir = fim - meio;

        // Arrays temporários para as duas metades
        String[] esquerda = new String[tamanhoEsq];
        String[] direita = new String[tamanhoDir];

        // Copia os dados para os arrays temporários
        for (int i = 0; i < tamanhoEsq; i++)
            esquerda[i] = array[inicio + i];
        for (int j = 0; j < tamanhoDir; j++)
            direita[j] = array[meio + 1 + j];

        // Compara elementos das duas metades e coloca em ordem no array original
        int i = 0, j = 0, k = inicio;
        while (i < tamanhoEsq && j < tamanhoDir) {
            // compareToIgnoreCase: compara alfabeticamente ignorando maiúsculas
            if (esquerda[i].compareToIgnoreCase(direita[j]) <= 0) {
                array[k] = esquerda[i];
                i++;
            } else {
                array[k] = direita[j];
                j++;
            }
            k++;
        }

        // Copia os elementos restantes da esquerda (se houver)
        while (i < tamanhoEsq) {
            array[k] = esquerda[i];
            i++;
            k++;
        }

        // Copia os elementos restantes da direita (se houver)
        while (j < tamanhoDir) {
            array[k] = direita[j];
            j++;
            k++;
        }
    }
}
