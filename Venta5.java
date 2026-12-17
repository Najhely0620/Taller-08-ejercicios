import java.util.Locale;
import java.util.Scanner;

public class Venta5 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int n;

        do {
            System.out.print("Cuantos articulos son? ");
            n = Integer.parseInt(teclado.nextLine());
        } while (n <= 0);

        String[] nombres = new String[n];
        int[] cantidades = new int[n];
        double[] precios = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Articulo " + (i + 1));
            System.out.print("Nombre: ");
            nombres[i] = teclado.nextLine();
            System.out.print("Cantidad: ");
            cantidades[i] = Integer.parseInt(teclado.nextLine());
            System.out.print("Precio unitario (con punto decimal): ");
            precios[i] = Double.parseDouble(teclado.nextLine());
        }

        double subtotal = 0;

        System.out.println();
        System.out.println("Cantidad  Item                  Precio Unitario    Precio Total");
        System.out.println("---------------------------------------------------------------");

        // Locale.US es para que salga como en el ejemplo: 3,063.48
        for (int i = 0; i < n; i++) {
            double total = cantidades[i] * precios[i];
            subtotal = subtotal + total;
            System.out.printf(Locale.US, "%-10d%-22s%,15.2f%,16.2f%n",
                    cantidades[i], nombres[i], precios[i], total);
        }

        double iva = subtotal * 0.12;
        double totalPagar = subtotal + iva;

        System.out.println("---------------------------------------------------------------");
        System.out.printf(Locale.US, "%47s%,16.2f%n", "Subtotal", subtotal);
        System.out.printf(Locale.US, "%47s%,16.2f%n", "IVA (12%)", iva);
        System.out.printf(Locale.US, "%47s%,16.2f%n", "Total a pagar", totalPagar);
    }
}
