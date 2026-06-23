// Relatorio.java
// Conta a frequência de cada tag encontrada no documento HTML
// Armazena nome e contagem em dois ArrayLists paralelos
import java.util.ArrayList;

public class Relatorio {
    private ArrayList<String> nomesTags;
    private ArrayList<Integer> contagens;

    public Relatorio() {
        nomesTags = new ArrayList<>();
        contagens = new ArrayList<>();
    }

    // Registra uma tag: se já existe incrementa, senão adiciona nova
    public void registrarTag(String nomeTag) {
        int indice = nomesTags.indexOf(nomeTag);
        if (indice == -1) {
            // Tag nova: adiciona nas duas listas
            nomesTags.add(nomeTag);
            contagens.add(1);
        } else {
            // Tag já existe: incrementa a contagem
            contagens.set(indice, contagens.get(indice) + 1);
        }
    }

    public ArrayList<String> getNomesTags() { return nomesTags; }
    public ArrayList<Integer> getContagens() { return contagens; }

    // Soma todas as contagens para obter o total de tags
    public int getTotalTags() {
        int total = 0;
        for (int c : contagens) total += c;
        return total;
    }

    // Retorna array de strings "tag | quantidade" para ordenação e exibição
    public String[] getTagsFormatadas() {
        String[] resultado = new String[nomesTags.size()];
        for (int i = 0; i < nomesTags.size(); i++) {
            resultado[i] = nomesTags.get(i) + " | " + contagens.get(i);
        }
        return resultado;
    }
}
