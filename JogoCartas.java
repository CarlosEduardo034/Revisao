import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class JogoCartas {

    private Deque<String> deque = new ArrayDeque<>();

    public void inserirInicio(String carta) {
        deque.addFirst(carta);
    }

    public void inserirFim(String carta) {
        deque.addLast(carta);
    }

    public String removerInicio() {
        return deque.pollFirst();
    }

    public String removerFim() {
        return deque.pollLast();
    }

    public String frente() {
        return deque.peekFirst();
    }

    public String tras() {
        return deque.peekLast();
    }

    public boolean estaVazio() {
        return deque.isEmpty();
    }

    public void inverter() {
        Deque<String> novo = new ArrayDeque<>();
        while (!deque.isEmpty()) {
            novo.addLast(deque.removeLast());
        }
        deque = novo;
    }

    public static void main(String[] args) {
        JogoCartas jogo = new JogoCartas();

        jogo.inserirFim("A");
        jogo.inserirFim("2");
        jogo.inserirFim("3");

        jogo.inverter();

        System.out.println("Primeira: " + jogo.frente());
        System.out.println("Última: " + jogo.tras());
    }
}
