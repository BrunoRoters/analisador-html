// Pilha.java
// Estrutura de pilha implementada manualmente com array
// Usada para validar o aninhamento das tags HTML (LIFO)
public class Pilha {
    private String[] dados;
    private int topo;
    private int capacidade;

    public Pilha(int capacidade) {
        this.capacidade = capacidade;
        this.dados = new String[capacidade];
        this.topo = -1; // -1 significa pilha vazia
    }

    // Adiciona elemento no topo da pilha
    public void empilhar(String valor) {
        if (topo == capacidade - 1) {
            System.out.println("Pilha cheia! Aumente a capacidade.");
            return;
        }
        topo++;
        dados[topo] = valor;
    }

    // Remove e retorna o elemento do topo
    public String desempilhar() {
        if (estaVazia()) return null;
        String valor = dados[topo];
        topo--;
        return valor;
    }

    // Consulta o topo sem remover
    public String verTopo() {
        if (estaVazia()) return null;
        return dados[topo];
    }

    public boolean estaVazia() {
        return topo == -1;
    }

    public int tamanho() {
        return topo + 1;
    }
}
