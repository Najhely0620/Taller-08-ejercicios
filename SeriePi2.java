import java.util.Scanner;

public class SeriePi2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int n;

        do {
            System.out.print("Ingrese n: ");
            n = teclado.nextInt();
        } while (n < 0);

        double suma = 0;
        int signo = 1;

        for (int i = 0; i <= n; i++) {
            suma = suma + signo / (2.0 * i + 1);
            signo = signo * -1;
        }

        // la serie da pi/4, por eso se multiplica por 4
        double pi = suma * 4;

        System.out.println("El valor de Pi es: " + pi);
    }
}
