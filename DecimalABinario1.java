import java.util.Scanner;

public class DecimalABinario1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int n;

        do {
            System.out.print("Ingrese un numero entero positivo: ");
            n = teclado.nextInt();
        } while (n <= 0);

        String binario = "";

        // divisiones sucesivas para 2
        while (n > 0) {
            int residuo = n % 2;
            binario = residuo + binario;
            n = n / 2;
        }

        System.out.println("El numero representado en el sistema binario es " + binario);
    }
}
