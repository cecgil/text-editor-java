import java.util.ArrayList;
import java.util.List;

public class TextEditor {
    public static void main(String[] args) throws Exception {

        List<StringBuilder> buffer = new ArrayList<>();
        buffer.add(new StringBuilder());
        int linha = 0;
        int coluna = 0;

        int ch;

        while((ch = System.in.read()) != 122) {
            StringBuilder atual = buffer.get(linha);
            atual.insert(coluna, ch);
            coluna++;

            if (ch == 10 || ch == 13) {
                StringBuilder linhaAtual = buffer.get(linha);
                String resto = atual.substring(coluna);
                atual.delete(coluna, linhaAtual.length());
                StringBuilder nova = new StringBuilder(resto);
                buffer.add(linha + 1, nova);
                linha++;
                coluna = 0;
            }
        }
    }
}
