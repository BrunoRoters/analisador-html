// AnalisadorHTML.java
// Classe principal: lê o arquivo linha por linha, identifica tags e valida a estrutura
import java.io.*;
import java.util.*;

public class AnalisadorHTML {

    // Lista de tags que não precisam de fechamento (singleton/void elements)
    private static final String[] TAGS_SINGLETON = {
        "meta", "base", "br", "col", "command", "embed",
        "hr", "img", "input", "link", "param", "source", "!doctype"
    };

    private Pilha pilha;
    private Fila filaErros;
    private ArvoreHTML arvore;
    private Relatorio relatorio;

    public AnalisadorHTML() {
        pilha = new Pilha(500);
        filaErros = new Fila(200);
        arvore = new ArvoreHTML();
        relatorio = new Relatorio();
    }

    // Verifica se uma tag é singleton (não precisa de fechamento)
    private boolean isSingleton(String nome) {
        String nomeLower = nome.toLowerCase();
        for (String s : TAGS_SINGLETON) {
            if (s.equals(nomeLower)) return true;
        }
        return false;
    }

    // Extrai o nome limpo da tag, ignorando atributos
    // Exemplo: "a href=\"site.com\"" → "a"
    // Exemplo: "/p" → "p"
    private String extrairNomeTag(String conteudo) {
        conteudo = conteudo.trim().toLowerCase();

        // Remove a barra do início se for tag de fechamento
        if (conteudo.startsWith("/")) {
            conteudo = conteudo.substring(1).trim();
        }

        // Pega só até o primeiro espaço ou barra (ignora atributos e auto-fechamento)
        int espaco = conteudo.indexOf(' ');
        if (espaco != -1) {
            conteudo = conteudo.substring(0, espaco);
        }

        // Remove barra no final de tags auto-fechadas: <br/>
        if (conteudo.endsWith("/")) {
            conteudo = conteudo.substring(0, conteudo.length() - 1);
        }

        return conteudo.trim();
    }

    // Extrai todas as tags encontradas em uma linha
    private List<Tag> extrairTagsDaLinha(String linha, int numeroLinha) {
        List<Tag> tags = new ArrayList<>();
        int i = 0;

        while (i < linha.length()) {
            // Procura próximo '<'
            int abre = linha.indexOf('<', i);
            if (abre == -1) break;

            // Procura o '>' correspondente
            int fecha = linha.indexOf('>', abre);
            if (fecha == -1) break;

            String conteudo = linha.substring(abre + 1, fecha);
            String conteudoTrim = conteudo.trim();

            // Ignora comentários HTML: <!-- ... -->
            if (conteudoTrim.startsWith("!--")) {
                i = fecha + 1;
                continue;
            }

            boolean ehFechamento = conteudoTrim.startsWith("/");
            String nomeTag = extrairNomeTag(conteudo);

            // Ignora tags com nome vazio ou inválido
            if (!nomeTag.isEmpty()) {
                tags.add(new Tag(nomeTag, numeroLinha, !ehFechamento));
            }

            i = fecha + 1;
        }

        return tags;
    }

    // Analisa o arquivo completo e retorna o resultado
    public ResultadoAnalise analisar(String caminhoArquivo) throws IOException {
        // Reinicia todas as estruturas para uma nova análise
        pilha = new Pilha(500);
        filaErros = new Fila(200);
        arvore = new ArvoreHTML();
        relatorio = new Relatorio();

        BufferedReader reader = new BufferedReader(new FileReader(caminhoArquivo));
        String linha;
        int numeroLinha = 0;

        while ((linha = reader.readLine()) != null) {
            numeroLinha++;

            // Ignora linhas vazias
            if (linha.trim().isEmpty()) continue;

            List<Tag> tags = extrairTagsDaLinha(linha, numeroLinha);

            for (Tag tag : tags) {
                // Registra a tag no relatório de frequência
                relatorio.registrarTag(tag.getNome());

                if (isSingleton(tag.getNome())) {
                    // Tags singleton: aparece na árvore mas não vai para a pilha
                    arvore.abrirTag(tag.getNome(), tag.getLinha());
                    arvore.fecharTag();
                    continue;
                }

                if (tag.isAbertura()) {
                    // Tag de abertura: empilha e adiciona nó na árvore
                    // Armazena "nome:linha" para saber onde foi aberta em caso de erro
                    pilha.empilhar(tag.getNome() + ":" + tag.getLinha());
                    arvore.abrirTag(tag.getNome(), tag.getLinha());

                } else {
                    // Tag de fechamento: verifica se corresponde ao topo da pilha
                    if (pilha.estaVazia()) {
                        // Pilha vazia: tag de fechamento sem abertura
                        String erro = "ERRO (linha " + tag.getLinha() + "): </"
                            + tag.getNome() + "> encontrada sem tag de abertura correspondente";
                        filaErros.enfileirar(erro);

                    } else {
                        String topoCompleto = pilha.verTopo();
                        String[] partes = topoCompleto.split(":");
                        String nomeTopo = partes[0];
                        String linhaTopo = partes[1];

                        if (nomeTopo.equals(tag.getNome())) {
                            // Fechamento correto: desempilha e sobe na árvore
                            pilha.desempilhar();
                            arvore.fecharTag();
                        } else {
                            // Fechamento errado: tag esperada é diferente da encontrada
                            String erro = "ERRO (linha " + tag.getLinha() + "): esperava </"
                                + nomeTopo + "> (aberta na linha " + linhaTopo
                                + "), mas encontrou </" + tag.getNome() + ">";
                            filaErros.enfileirar(erro);
                        }
                    }
                }
            }
        }

        reader.close();

        // Ao final, qualquer tag que ainda estiver na pilha nunca foi fechada
        while (!pilha.estaVazia()) {
            String topoCompleto = pilha.desempilhar();
            String[] partes = topoCompleto.split(":");
            String nomeTopo = partes[0];
            String linhaTopo = partes[1];
            String erro = "ERRO: tag <" + nomeTopo + "> aberta na linha "
                + linhaTopo + " nunca foi fechada";
            filaErros.enfileirar(erro);
        }

        return new ResultadoAnalise(filaErros, relatorio, arvore, numeroLinha);
    }
}
