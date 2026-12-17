import java.util.Scanner;

public class SueldoMasAlto1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int n;

        do {
            System.out.print("Cuantos empleados son? ");
            n = Integer.parseInt(teclado.nextLine());
        } while (n <= 0);

        String[] nombres = new String[n];
        double[] sueldos = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Nombre del empleado " + (i + 1) + ": ");
            nombres[i] = teclado.nextLine();
            System.out.print("Sueldo (con punto decimal): ");
            sueldos[i] = Double.parseDouble(teclado.nextLine());
        }

        double mayor = sueldos[0];

        for (int i = 1; i < n; i++) {
            if (sueldos[i] > mayor) {
                mayor = sueldos[i];
            }
        }

        System.out.println("El sueldo mas alto es: " + mayor);
        System.out.println("Lo ganan:");

        for (int i = 0; i < n; i++) {
            if (sueldos[i] == mayor) {
                System.out.println("- " + nombres[i]);
            }
        }
    }
}
