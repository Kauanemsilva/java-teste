import java.util.*;

public class SalaDeEspera {

    private static class Evento {
        int instante;
        int delta;

        Evento(int instante, int delta) {
            this.instante = instante;
            this.delta = delta;
        }
    }

    private static int calcularPico(int n, int[] entradas, int[] saidas) {
        List<Evento> eventos = new ArrayList<>(2 * n);

        for (int i = 0; i < n; i++) {
            eventos.add(new Evento(entradas[i], +1));
            eventos.add(new Evento(saidas[i], -1));
        }

        eventos.sort((a, b) -> {
            if (a.instante != b.instante) return Integer.compare(a.instante, b.instante);
            return Integer.compare(a.delta, b.delta); // saída antes da entrada no mesmo instante
        });

        int atual = 0;
        int pico = 0;
        for (Evento ev : eventos) {
            atual += ev.delta;
            pico = Math.max(pico, atual);
        }
        return pico;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());

        int[] entradas = new int[n];
        int[] saidas = new int[n];

        StringTokenizer stEntradas = new StringTokenizer(sc.nextLine());
        StringTokenizer stSaidas = new StringTokenizer(sc.nextLine());

        for (int i = 0; i < n; i++) {
            entradas[i] = Integer.parseInt(stEntradas.nextToken());
            saidas[i] = Integer.parseInt(stSaidas.nextToken());
        }

        System.out.println(calcularPico(n, entradas, saidas));
    }
}