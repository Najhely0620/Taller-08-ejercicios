import java.util.Scanner;

public class ListaNumAbundantes1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese N: ");
        int n = teclado.nextInt();

        System.out.print("Los numeros abundantes entre 0 y " + n + " son: ");
        boolean primero = true;

        for (int i = 1; i <= n; i++) {
            int suma = 0;

            // sumamos los divisores sin contar al mismo numero
            for (int j = 1; j <= i / 2; j++) {
                if (i % j == 0) {
                    suma = suma + j;
                }
            }

            if (suma > i) {
                if (primero == false) {
                    System.out.print(", ");
                }
                System.out.print(i);
                primero = false;
            }
        }
        System.out.println();
    }
}
