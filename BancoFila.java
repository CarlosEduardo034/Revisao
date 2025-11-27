import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class BancoFila {

    private Queue<Integer> fila = new LinkedList<>();

    public void enfileirar(int senha) {
        fila.add(senha);
    }

    public Integer desenfileirar() {
        if (fila.isEmpty()) return null;
        return fila.remove();
    }

    public Integer frente() {
        return fila.peek();
    }

    public int tamanho() {
        return fila.size();
    }

    public boolean estaVazia() {
        return fila.isEmpty();
    }

    public static void main(String[] args) {
        BancoFila sistema = new BancoFila();
        Scanner sc = new Scanner(System.in);

        int opc;
        do {
            System.out.println("\n1 - Pegar senha");
            System.out.println("2 - próximo");
            System.out.println("3 - aguardando");
            System.out.println("4 - Próxima");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opc = sc.nextInt();

            switch (opc) {
                case 1 -> {
                    int senha = sistema.tamanho() + 1;
                    sistema.enfileirar(senha);
                    System.out.println("Senha: " + senha);
                }
                case 2 -> {
                    Integer prox = sistema.desenfileirar();
                    if (prox == null)
                        System.out.println("Fila vazia.");
                    else
                        System.out.println("Chamando: " + prox);
                }
                case 3 -> System.out.println("Aguardando; " + sistema.tamanho());
                case 4 -> System.out.println("Próximo: " + sistema.frente());
            }
        } while (opc != 0);
        sc.close();
    }
}
