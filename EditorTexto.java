import java.util.Scanner;

class No {
    String texto;
    No ant;
    No prox;

    public No(String texto) {
        this.texto = texto;
    }
}

public class EditorTexto {

    private No inicio = null;
    private No fim = null;

    public void inserirInicio(String linha) {
        No novo = new No(linha);
        if (inicio == null) {
            inicio = fim = novo;
        } else {
            novo.prox = inicio;
            inicio.ant = novo;
            inicio = novo;
        }
    }

    public void inserirFim(String linha) {
        No novo = new No(linha);
        if (fim == null) {
            inicio = fim = novo;
        } else {
            fim.prox = novo;
            novo.ant = fim;
            fim = novo;
        }
    }

    public void inserirPosicao(String linha, int pos) {
        if (pos <= 1) {
            inserirInicio(linha);
            return;
        }

        No atual = inicio;
        int cont = 1;
        while (atual != null && cont < pos) {
            atual = atual.prox;
            cont++;
        }

        if (atual == null) { 
            inserirFim(linha);
        } else {
            No novo = new No(linha);
            No anterior = atual.ant;

            anterior.prox = novo;
            novo.ant = anterior;

            novo.prox = atual;
            atual.ant = novo;
        }
    }

    public void remover(int pos) {
        if (inicio == null) return;

        if (pos == 1) {
            inicio = inicio.prox;
            if (inicio != null) inicio.ant = null;
            else fim = null;
            return;
        }

        No atual = inicio;
        int cont = 1;

        while (atual != null && cont < pos) {
            atual = atual.prox;
            cont++;
        }

        if (atual == null) return;

        No anterior = atual.ant;
        No proximo = atual.prox;

        if (anterior != null) anterior.prox = proximo;
        if (proximo != null) proximo.ant = anterior;

        if (atual == fim) fim = anterior;
    }

    public void exibirFrente() {
        No atual = inicio;
        while (atual != null) {
            System.out.println(atual.texto);
            atual = atual.prox;
        }
    }

    public void exibirTras() {
        No atual = fim;
        while (atual != null) {
            System.out.println(atual.texto);
            atual = atual.ant;
        }
    }

    public static void main(String[] args) {
        EditorTexto editor = new EditorTexto();
        Scanner sc = new Scanner(System.in);

        editor.inserirFim("Linha 1");
        editor.inserirFim("Linha 2");
        editor.inserirFim("Linha 3");

        System.out.println("Conteúdo:\n");
        editor.exibirFrente();

        sc.close();
    }
}
