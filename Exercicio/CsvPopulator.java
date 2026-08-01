import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import javax.swing.JOptionPane;

public class CsvPopulator {
    private static final String filePath = "registros.csv";
    
// Títulos dos livros
private static final String[] titulo = {
    "A Natureza Da Mordida", "Tudo É Rio", "Véspera", "A Cabeça Do Santo",
    "Oração Para Desaparecer", "O Peso Do Pássaro Morto",
    "Pequena Coreografia Do Adeus", "Os Sete Maridos De Evelyn Hugo",
    "Orgulho E Preconceito", "Razão E Sensibilidade", "Jane Eyre",
    "Frankenstein", "O Conto Da Aia", "A Cor Púrpura", "Hibisco Roxo",
    "Meio Sol Amarelo", "Americana", "Pequenas Grandes Mentiras",
    "As Coisas Que Perdemos No Fogo", "Nossa Parte De Noite",
    "A Casa Dos Espíritos", "Eva Luna", "Persépolis", "A Vegetariana",
    "Ponciá Vicêncio", "Olhos D’Água", "Quarto De Despejo",
    "Um Defeito De Cor", "A Hora Da Estrela", "Perto Do Coração Selvagem",
    "O Lustre", "Um Sopro De Vida", "Água Viva", "Beloved", "Jazz",
    "O Príncipe Cruel", "A Bruxa Não Vai Para A Fogueira Neste Livro",
    "Outros Jeitos De Usar A Boca", "Coisas Óbvias Sobre O Amor",
    "A Depressão De Uma Borboleta Azul", "Corte De Espinhos E Rosas",
    "A Redoma De Vidro", "Os Testamentos", "As Brumas De Avalon",
    "A Vida Invisível De Addie Larue", "O Povo Do Ar",
    "Comer, Rezar, Amar", "Mulheres Que Correm Com Os Lobos",
    "O Lírio E O Cálice"
};

// Autores
private static final String[] autor = {
    "Carla Madeira", "Carla Madeira", "Carla Madeira", "Socorro Acioli",
    "Socorro Acioli", "Aline Bei", "Aline Bei", "Taylor Jenkins Reid",
    "Jane Austen", "Jane Austen", "Charlotte Brontë", "Mary Shelley",
    "Margaret Atwood", "Alice Walker", "Chimamanda Ngozi Adichie",
    "Chimamanda Ngozi Adichie", "Chimamanda Ngozi Adichie",
    "Liane Moriarty", "Mariana Enriquez", "Mariana Enriquez",
    "Isabel Allende", "Isabel Allende", "Marjane Satrapi", "Han Kang",
    "Conceição Evaristo", "Conceição Evaristo", "Carolina Maria De Jesus",
    "Ana Maria Gonçalves", "Clarice Lispector", "Clarice Lispector",
    "Clarice Lispector", "Clarice Lispector", "Clarice Lispector",
    "Toni Morrison", "Toni Morrison", "Holly Black",
    "Amanda Lovelace", "Rupi Kaur", "Clara Savelli",
    "Shana Gamber", "Sarah J. Maas", "Sylvia Plath",
    "Margaret Atwood", "Marion Zimmer Bradley",
    "V. E. Schwab", "Holly Black", "Elizabeth Gilbert",
    "Clarissa Pinkola Estés", "Aline Bei"
};

// Ano de lançamento
private static final String[] data = {
    "2018", "2014", "2021", "2014", "2023", "2017", "2021", "2017",
    "1813", "1811", "1847", "1818", "1985", "1982", "2003", "2006",
    "2013", "2014", "2016", "2019", "1982", "1987", "2000", "2007",
    "2003", "2014", "1960", "2006", "1977", "1943", "1946", "1978",
    "1973", "1987", "1992", "2018", "2018", "2014", "2020", "2021",
    "2015", "1963", "2019", "1983", "2020", "2018", "2006", "1992",
    "2021"
};

// Gêneros
private static final String[] genero = {
    "Ficção", "Ficção", "Ficção", "Romance", "Realismo Mágico",
    "Ficção", "Romance", "Romance", "Romance", "Romance", "Romance",
    "Ficção Científica", "Distopia", "Ficção", "Ficção", "Ficção",
    "Ficção", "Ficção", "Terror", "Terror", "Ficção", "Ficção",
    "Graphic Novel", "Ficção", "Ficção", "Contos", "Diário", "Ficção",
    "Ficção", "Ficção", "Ficção", "Ficção", "Ficção", "Ficção",
    "Ficção", "Fantasia", "Poesia", "Poesia", "Romance", "Romance",
    "Fantasia", "Ficção", "Distopia", "Fantasia", "Fantasia", "Fantasia",
    "Memórias", "Psicologia", "Ficção"
};

    public static void popularArquivoCsv() {
        Random random = new Random();

        try (FileWriter writer = new FileWriter(filePath, true)) {

            for (int i = 0; i < 50; i++) {
                String t = titulo[random.nextInt(titulo.length)];
                String a = autor[random.nextInt(autor.length)];
                String d = data[random.nextInt(data.length)];
                String g = genero[random.nextInt(genero.length)];

                // <-- FORMATO AJUSTADO -->
                String linha = t + " - " + a + " | " + d + " - " + g;

                writer.write(linha + "\n");
                System.out.println(linha);
            }

            JOptionPane.showMessageDialog(null,
                "50 registros adicionados no formato correto!");

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                "Erro ao gravar no arquivo: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        popularArquivoCsv();
    }

    public static String getFilePath() {
        return filePath;
    }
}
