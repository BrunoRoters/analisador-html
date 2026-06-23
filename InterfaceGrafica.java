// InterfaceGrafica.java
// Interface gráfica com Swing — ponto de entrada do programa
// Possui abas para: status, frequência de tags, erros e hierarquia HTML
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class InterfaceGrafica extends JFrame {

    private JTextArea areaHierarquia;
    private JTextArea areaErros;
    private JTextArea areaStatus;
    private JTable tabelaFrequencia;
    private DefaultTableModel modeloTabela;
    private JLabel labelArquivo;
    private JTabbedPane abas;
    private AnalisadorHTML analisador;

    public InterfaceGrafica() {
        analisador = new AnalisadorHTML();
        configurarJanela();
        criarComponentes();
    }

    private void configurarJanela() {
        setTitle("Analisador de HTML — Estruturas de Dados — 3º Semestre");
        setSize(950, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // centraliza na tela
        setLayout(new BorderLayout(8, 8));
    }

    private void criarComponentes() {

        // === PAINEL SUPERIOR: seleção de arquivo ===
        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        painelTopo.setBackground(new Color(45, 45, 48));

        JButton btnSelecionar = new JButton("Selecionar Arquivo HTML / TXT");
        btnSelecionar.setBackground(new Color(0, 122, 204));
        btnSelecionar.setForeground(Color.WHITE);
        btnSelecionar.setFocusPainted(false);
        btnSelecionar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnSelecionar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSelecionar.addActionListener(e -> selecionarArquivo());

        labelArquivo = new JLabel("Nenhum arquivo selecionado");
        labelArquivo.setForeground(Color.LIGHT_GRAY);
        labelArquivo.setFont(new Font("SansSerif", Font.PLAIN, 12));

        painelTopo.add(btnSelecionar);
        painelTopo.add(labelArquivo);
        add(painelTopo, BorderLayout.NORTH);

        // === PAINEL CENTRAL: abas com resultado ===
        abas = new JTabbedPane();
        abas.setFont(new Font("SansSerif", Font.PLAIN, 13));

        // --- Aba 1: Status geral ---
        areaStatus = new JTextArea("Selecione um arquivo para iniciar a análise.");
        areaStatus.setEditable(false);
        areaStatus.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaStatus.setMargin(new Insets(10, 10, 10, 10));
        abas.addTab("  Status  ", new JScrollPane(areaStatus));

        // --- Aba 2: Tabela de frequência de tags ---
        modeloTabela = new DefaultTableModel(new String[]{"Tag", "Quantidade"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // impede edição da tabela
            }
        };
        tabelaFrequencia = new JTable(modeloTabela);
        tabelaFrequencia.setRowHeight(24);
        tabelaFrequencia.setFont(new Font("Monospaced", Font.PLAIN, 13));
        tabelaFrequencia.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        tabelaFrequencia.setSelectionBackground(new Color(0, 122, 204));
        abas.addTab("  Frequência de Tags  ", new JScrollPane(tabelaFrequencia));

        // --- Aba 3: Erros ---
        areaErros = new JTextArea("Nenhuma análise realizada ainda.");
        areaErros.setEditable(false);
        areaErros.setForeground(new Color(200, 50, 50));
        areaErros.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaErros.setMargin(new Insets(10, 10, 10, 10));
        abas.addTab("  Erros  ", new JScrollPane(areaErros));

        // --- Aba 4: Hierarquia HTML ---
        areaHierarquia = new JTextArea("Nenhuma análise realizada ainda.");
        areaHierarquia.setEditable(false);
        areaHierarquia.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaHierarquia.setMargin(new Insets(10, 10, 10, 10));
        abas.addTab("  Hierarquia HTML  ", new JScrollPane(areaHierarquia));

        add(abas, BorderLayout.CENTER);

        // === PAINEL INFERIOR: rodapé ===
        JPanel painelRodape = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelRodape.setBackground(new Color(45, 45, 48));
        JLabel rodape = new JLabel("  Analisador de HTML com Estruturas de Dados — Ciência da Computação — FURB");
        rodape.setForeground(Color.GRAY);
        rodape.setFont(new Font("SansSerif", Font.ITALIC, 11));
        painelRodape.add(rodape);
        add(painelRodape, BorderLayout.SOUTH);
    }

    // Abre o seletor de arquivos e inicia a análise
    private void selecionarArquivo() {
        JFileChooser seletor = new JFileChooser();
        seletor.setDialogTitle("Selecione um arquivo HTML ou TXT");
        seletor.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
            "Arquivos HTML e TXT (*.html, *.htm, *.txt)", "html", "htm", "txt"
        ));

        int resultado = seletor.showOpenDialog(this);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            File arquivo = seletor.getSelectedFile();
            labelArquivo.setText(arquivo.getName() + "  —  " + arquivo.getAbsolutePath());
            analisarArquivo(arquivo.getAbsolutePath());
        }
    }

    // Executa a análise e preenche as abas com os resultados
    private void analisarArquivo(String caminho) {
        try {
            ResultadoAnalise resultado = analisador.analisar(caminho);

            // === Preenche Aba Status ===
            StringBuilder status = new StringBuilder();
            status.append("=== RESULTADO DA ANÁLISE ===\n\n");
            status.append("Arquivo analisado : ").append(caminho).append("\n");
            status.append("Total de linhas   : ").append(resultado.getTotalLinhas()).append("\n");
            status.append("Total de tags     : ").append(resultado.getRelatorio().getTotalTags()).append("\n");
            status.append("Tags distintas    : ").append(resultado.getRelatorio().getNomesTags().size()).append("\n\n");

            if (resultado.isValido()) {
                status.append("✅  HTML VÁLIDO — Nenhum erro estrutural encontrado!");
            } else {
                status.append("❌  HTML COM ERROS — ")
                      .append(resultado.getErros().tamanho())
                      .append(" erro(s) encontrado(s). Veja a aba 'Erros' para detalhes.");
            }
            areaStatus.setText(status.toString());

            // === Preenche Aba Erros ===
            if (resultado.isValido()) {
                areaErros.setForeground(new Color(0, 150, 0));
                areaErros.setText("Nenhum erro encontrado. HTML válido! ✅");
            } else {
                areaErros.setForeground(new Color(200, 50, 50));
                StringBuilder errosTxt = new StringBuilder();
                errosTxt.append("=== ERROS ENCONTRADOS ===\n\n");
                String[] erros = resultado.getErros().getTodosErros();
                for (int i = 0; i < erros.length; i++) {
                    errosTxt.append((i + 1)).append(". ").append(erros[i]).append("\n");
                }
                areaErros.setText(errosTxt.toString());
            }

            // === Preenche Aba Frequência (ordenada com MergeSort) ===
            modeloTabela.setRowCount(0); // limpa tabela
            String[] tagsFormatadas = resultado.getRelatorio().getTagsFormatadas();
            MergeSort.ordenar(tagsFormatadas); // ordena alfabeticamente!
            for (String tagFormatada : tagsFormatadas) {
                String[] partes = tagFormatada.split(" \\| ");
                if (partes.length == 2) {
                    modeloTabela.addRow(new Object[]{"<" + partes[0] + ">", partes[1]});
                }
            }

            // === Preenche Aba Hierarquia ===
            String hierarquia = resultado.getArvore().gerarTextoHierarquia();
            if (hierarquia.trim().isEmpty()) {
                areaHierarquia.setText("Nenhuma tag encontrada no arquivo.");
            } else {
                areaHierarquia.setText("=== HIERARQUIA DO DOCUMENTO ===\n\n" + hierarquia);
            }

            // Vai para a aba de status automaticamente
            abas.setSelectedIndex(0);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Erro ao ler o arquivo:\n" + ex.getMessage(),
                "Erro de Leitura",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // Ponto de entrada do programa
    public static void main(String[] args) {
        // Tenta usar o Look and Feel do sistema operacional
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Se falhar, usa o padrão do Java mesmo
        }

        // Cria e exibe a janela na thread de eventos do Swing
        SwingUtilities.invokeLater(() -> {
            new InterfaceGrafica().setVisible(true);
        });
    }
}
