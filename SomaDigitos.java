import java.util.Scanner;

public class SomaDigitos {

    public static int soma(int n) {
        if (n < 10) return n;        
        return n % 10 + soma(n / 10);   
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = sc.nextInt();
        System.out.println("Soma dos dígitos = " + soma(n));
        sc.close();
    }
}
