// ArvoreHTML.java
// Monta a hierarquia do documento HTML como uma árvore de nós
// Cada tag abre um nível, cada fechamento sobe um nível
public class ArvoreHTML {
    private NoArvore raiz;
    private NoArvore noAtual;

    public ArvoreHTML() {
        // Nó raiz fictício que representa o documento inteiro
        raiz = new NoArvore("documento", 0);
        noAtual = raiz;
    }

    // Chamado quando encontra uma tag de abertura
    public void abrirTag(String nomeTag, int linha) {
        NoArvore novo = new NoArvore(nomeTag, linha);
        noAtual.adicionarFilho(novo);
        noAtual = novo; // desce na hierarquia
    }

    // Chamado quando encontra uma tag de fechamento válida
    public void fecharTag() {
        if (noAtual.pai != null) {
            noAtual = noAtual.pai; // sobe na hierarquia
        }
    }

    // Gera representação textual com indentação para exibição
    public String gerarTextoHierarquia() {
        StringBuilder sb = new StringBuilder();
        gerarTextoRecursivo(raiz, 0, sb);
        return sb.toString();
    }

    private void gerarTextoRecursivo(NoArvore no, int nivel, StringBuilder sb) {
        // Não exibe o nó raiz "documento"
        if (nivel > 0) {
            for (int i = 0; i < nivel - 1; i++) {
                sb.append("    ");
            }
            sb.append("└─ <").append(no.nomeTag).append(">");
            sb.append("   (linha ").append(no.linha).append(")\n");
        }
        for (NoArvore filho : no.filhos) {
            gerarTextoRecursivo(filho, nivel + 1, sb);
        }
    }

    public NoArvore getRaiz() {
        return raiz;
    }
}
