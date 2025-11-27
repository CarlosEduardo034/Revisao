import java.util.Scanner;
import java.util.Stack;

public class DecimalParaBinario {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> pilha = new Stack<>();

        System.out.print("Digite um número decimal: ");
        int n = sc.nextInt();

        int original = n;

        while (n > 0) {
            pilha.push(n % 2);
            n = n / 2;
        }

        System.out.print("Binário de " + original + " = ");
        while (!pilha.isEmpty()) {
            System.out.print(pilha.pop());
        }
        System.out.println();

        sc.close();
    }
}
