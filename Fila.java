// Fila.java
// Estrutura de fila implementada manualmente com array circular
// Usada para armazenar os erros na ordem em que foram encontrados (FIFO)
public class Fila {
    private String[] dados;
    private int inicio;
    private int fim;
    private int quantidade;
    private int capacidade;

    public Fila(int capacidade) {
        this.capacidade = capacidade;
        this.dados = new String[capacidade];
        this.inicio = 0;
        this.fim = 0;
        this.quantidade = 0;
    }

    // Insere no final da fila
    public void enfileirar(String valor) {
        if (quantidade == capacidade) {
            System.out.println("Fila cheia! Aumente a capacidade.");
            return;
        }
        dados[fim] = valor;
        fim = (fim + 1) % capacidade; // avança de forma circular
        quantidade++;
    }

    // Remove e retorna o primeiro da fila
    public String desenfileirar() {
        if (estaVazia()) return null;
        String valor = dados[inicio];
        inicio = (inicio + 1) % capacidade;
        quantidade--;
        return valor;
    }

    public boolean estaVazia() {
        return quantidade == 0;
    }

    public int tamanho() {
        return quantidade;
    }

    // Retorna todos os erros sem remover (para exibição)
    public String[] getTodosErros() {
        String[] erros = new String[quantidade];
        for (int i = 0; i < quantidade; i++) {
            erros[i] = dados[(inicio + i) % capacidade];
        }
        return erros;
    }
}
