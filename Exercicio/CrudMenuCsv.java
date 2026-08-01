import java.awt.Dimension;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class CrudMenuCsv {

    private static final String filePath = "registros.csv";
    // Delimitador usado em todo o arquivo CSV para formatação de texto
    private static final String DELIMITER = " - ";
 
    public static void main(String[] args) {
        // CORREÇÃO: Adicionada a chamada da classe para JoptionPane
        while (true) {
            String[] options = {
                    "Adicionar", "Listar", "Atualizar", "Remover", "Sair"
            };

            int choice = JOptionPane.showOptionDialog(null,
                    "Escolha uma opção", "Menu CRUD",
                    JOptionPane.DEFAULT_OPTION, // CORREÇÃO
                    JOptionPane.INFORMATION_MESSAGE,
                    null, options, options[0]);

            switch (choice) {
                case 0 -> adicionarRegistro();
                case 1 -> listarRegistros();
                case 2 -> atualizarRegistro();
                case 3 -> removerRegistro();
                case 4 -> {
                    JOptionPane.showMessageDialog(null,
                            "Encerrando o programa.");
                    System.exit(0);
                }
                default -> JOptionPane.showMessageDialog(null,
                        "Opção inválida.");
            }
        }
    }

    // --- FUNÇÕES CRUD ---

    private static void adicionarRegistro() {
        
        String titulo = JOptionPane.showInputDialog("Digite o Titulo:");
        String autor = JOptionPane.showInputDialog("Digite o Autor:");
        String data = JOptionPane.showInputDialog("Digite o Ano da Publicação:");
        String genero = JOptionPane.showInputDialog("Digite o Gênero:");
        
        // CORREÇÃO: Usando a constante DELIMITER da classe e método void
        try (FileWriter writer = new FileWriter(filePath, true)) { 
            
            writer.append(titulo).append(DELIMITER)
                  .append(autor).append(DELIMITER)
                  .append(data).append(DELIMITER)
                  .append(genero)
                  .append("\n");
                    
            JOptionPane.showMessageDialog(null, "Registro adicionado com sucesso!");

        } catch (IOException e) {
            
            JOptionPane.showMessageDialog(null, "Erro ao gravar no arquivo.");
        }
    }


   private static void listarRegistros() {
    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        
        StringBuilder registros = new StringBuilder();
        String linha;

        registros.append("Registros: \nTitulo - Autor - Ano - Gênero \n");

        while ((linha = reader.readLine()) != null) {
            registros.append(linha).append("\n");
        }

        // Criar área de texto
        JTextArea area = new JTextArea(registros.toString());
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        // Criar scroll
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(450, 300));

        // Exibir
        JOptionPane.showMessageDialog(null, scroll, "Registros", JOptionPane.INFORMATION_MESSAGE);

    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, 
            "Erro ao ler o arquivo.",
            "Erro", 
            JOptionPane.ERROR_MESSAGE
        );
    }
}


    private static void atualizarRegistro() {
        List<String> registros = lerRegistros();
        if (registros.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Nenhum registro encontrado.");
            return;
        }
        
        // CORREÇÃO: Utilizando a chamada de classe JOptionPane
        String nomeBusca = JOptionPane.showInputDialog( 
                "Digite o TITULO do registro a ser atualizado:");

        boolean encontrado = false;
        for (int i = 0; i < registros.size(); i++) {
            // CORREÇÃO: Usando a constante DELIMITER no split
            String[] dados = registros.get(i).split(DELIMITER); 
            
            if (dados[0].equalsIgnoreCase(nomeBusca)) {
                // CORREÇÃO: Utilizando a chamada de classe JOptionPane
                String novoTitulo = JOptionPane.showInputDialog("Digite o novo Titulo:");
                String novoAutor = JOptionPane.showInputDialog("Digite o novo Autor:");
                String novaData = JOptionPane.showInputDialog("Digite o novo Ano de Publicação:");
                String novoGenero = JOptionPane.showInputDialog("Digite o novo Gênero:");

                // CORREÇÃO: Usando a constante DELIMITER para remontar a linha
                registros.set(i, novoTitulo + DELIMITER + novoAutor + DELIMITER +
                                    novaData + DELIMITER + novoGenero);
                encontrado = true;
                break;
            }
        }
        if (encontrado) {
            escreverRegistros(registros);
            JOptionPane.showMessageDialog(null,
                    "Registro atualizado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(null,
                    "Registro não encontrado.");
        }
    }

    private static void removerRegistro() {
        List<String> registros = lerRegistros();
        if (registros.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Nenhum registro encontrado.");
            return;
        }
        
        // CORREÇÃO: Utilizando a chamada de classe JOptionPane
        String nomeBusca = JOptionPane.showInputDialog( 
                "Digite o TITULO do registro a ser removido:");
        
        // CORREÇÃO: Usando a constante DELIMITER no split da lambda
        boolean encontrado = registros.removeIf(registro -> 
            registro.split(DELIMITER)[0].equalsIgnoreCase(nomeBusca));
            
        if (encontrado) {
            escreverRegistros(registros);
            JOptionPane.showMessageDialog(null,
                    "Registro removido com sucesso!");
        } else {
            JOptionPane.showMessageDialog(null,
                    "Registro não encontrado.");
        }
    }

    // --- FUNÇÕES DE ARQUIVO (HELPERS) ---

    private static List<String> lerRegistros() {
        List<String> registros = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (!linha.trim().isEmpty()) { // Ignora linhas vazias
                    registros.add(linha);
                }
            }
        } catch (IOException e) {
            // Não mostra erro se o arquivo não existe, apenas retorna lista vazia
        }
        return registros;
    }

    // Esta função SOBRESCREVE o arquivo inteiro com a lista atualizada
    private static void escreverRegistros(List<String> registros) {
        // Não usa 'true' (append) para sobrescrever o arquivo
        try (FileWriter writer = new FileWriter(filePath)) { 
            for (String registro : registros) {
                writer.append(registro).append("\n");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao escrever no arquivo.");
        }
    }

    public static String getFilePath() {
        return filePath;
    }
}   