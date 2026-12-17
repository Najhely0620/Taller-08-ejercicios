import java.util.Scanner;

public class CuentaCifras1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numero;

        // se repite hasta que el numero sea positivo
        do {
            System.out.print("Ingrese un numero entero positivo: ");
            numero = teclado.nextInt();
        } while (numero <= 0);

        int aux = numero;
        int cifras = 0;

        while (aux > 0) {
            aux = aux / 10;
            cifras++;
        }

        System.out.println("El numero " + numero + " tiene " + cifras + " cifras");
    }
}
