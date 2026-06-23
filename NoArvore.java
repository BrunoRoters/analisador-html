// NoArvore.java
// Representa um nó da árvore hierárquica do HTML
// Cada nó é uma tag, com referência ao pai e lista de filhos
import java.util.ArrayList;

public class NoArvore {
    public String nomeTag;
    public int linha;
    public NoArvore pai;
    public ArrayList<NoArvore> filhos;

    public NoArvore(String nomeTag, int linha) {
        this.nomeTag = nomeTag;
        this.linha = linha;
        this.filhos = new ArrayList<>();
        this.pai = null;
    }

    public void adicionarFilho(NoArvore filho) {
        filho.pai = this;
        this.filhos.add(filho);
    }
}
