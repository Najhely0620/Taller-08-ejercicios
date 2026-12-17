import java.util.Scanner;

public class BusquedaRepetidos1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int n;

        do {
            System.out.print("Cuantos valores tiene el vector? ");
            n = teclado.nextInt();
        } while (n <= 0);

        int[] vector = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Valor " + (i + 1) + ": ");
            vector[i] = teclado.nextInt();
        }

        int ultimo = vector[n - 1];
        int contador = 0;
        String posiciones = "";

        for (int i = 0; i < n; i++) {
            if (vector[i] == ultimo) {
                contador++;
                if (contador > 1) {
                    posiciones = posiciones + ", ";
                }
                posiciones = posiciones + (i + 1);
            }
        }

        System.out.println("El ultimo elemento " + ultimo + ", se repite " + contador
                + " veces en las posiciones " + posiciones + ".");
    }
}
