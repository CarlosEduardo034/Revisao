import java.util.LinkedList;
import java.util.Scanner;

public class HistoricoWeb {

    private LinkedList<String> pilha = new LinkedList<>();

    public void visitar(String url) {
        pilha.push(url);
    }

    public String voltar() {
        if (pilha.isEmpty()) return null;
        return pilha.pop();
    }

    public String atual() {
        return pilha.peek();
    }

    public void exibir() {
        for (String s : pilha) System.out.println(s);
    }

    public void limpar() {
        pilha.clear();
    }

    public static void main(String[] args) {
        HistoricoWeb h = new HistoricoWeb();
        h.visitar("google.com");
        h.visitar("youtube.com");
        h.exibir();
    }
}
