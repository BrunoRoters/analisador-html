// Tag.java
// Representa uma tag HTML encontrada no arquivo
public class Tag {
    private String nome;      // ex: "p", "div", "html"
    private int linha;        // em qual linha do arquivo foi encontrada
    private boolean abertura; // true = <p>, false = </p>

    public Tag(String nome, int linha, boolean abertura) {
        this.nome = nome.toLowerCase(); // sempre minúsculo
        this.linha = linha;
        this.abertura = abertura;
    }

    public String getNome() { return nome; }
    public int getLinha() { return linha; }
    public boolean isAbertura() { return abertura; }

    @Override
    public String toString() {
        if (abertura) return "<" + nome + "> (linha " + linha + ")";
        else return "</" + nome + "> (linha " + linha + ")";
    }
}
