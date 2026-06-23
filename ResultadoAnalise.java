// ResultadoAnalise.java
// Agrupa os resultados de uma análise para facilitar o retorno do AnalisadorHTML
public class ResultadoAnalise {
    private Fila erros;
    private Relatorio relatorio;
    private ArvoreHTML arvore;
    private int totalLinhas;

    public ResultadoAnalise(Fila erros, Relatorio relatorio, ArvoreHTML arvore, int totalLinhas) {
        this.erros = erros;
        this.relatorio = relatorio;
        this.arvore = arvore;
        this.totalLinhas = totalLinhas;
    }

    // Retorna true se nenhum erro foi encontrado
    public boolean isValido() {
        return erros.estaVazia();
    }

    public Fila getErros() { return erros; }
    public Relatorio getRelatorio() { return relatorio; }
    public ArvoreHTML getArvore() { return arvore; }
    public int getTotalLinhas() { return totalLinhas; }
}
