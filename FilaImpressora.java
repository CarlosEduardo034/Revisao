import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

class Documento {
    String nome;
    int paginas;

    public Documento(String nome, int paginas) {
        this.nome = nome;
        this.paginas = paginas;
    }

    public String toString() {
        return nome + " (" + paginas + " páginas)";
    }
}

public class FilaImpressora {

    private Queue<Documento> fila = new LinkedList<>();

    public void adicionarDocumento(String nome, int paginas) {
        fila.add(new Documento(nome, paginas));
    }

    public Documento processar() {
        return fila.poll();
    }

    public boolean cancelar(String nome) {
        return fila.removeIf(doc -> doc.nome.equalsIgnoreCase(nome));
    }

    public int totalPaginas() {
        int soma = 0;
        for (Documento d : fila) soma += d.paginas;
        return soma;
    }

    public void mostrarFila() {
        for (Documento d : fila) System.out.println(d);
    }

    public static void main(String[] args) {
        FilaImpressora f = new FilaImpressora();
        f.adicionarDocumento("Trabalho.pdf", 12);
        f.adicionarDocumento("Foto.png", 2);
        f.mostrarFila();
    }
}
