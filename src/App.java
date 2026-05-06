import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] datos = {12, -7, 25, 0, -15, 33, 19, -22, 5, 48, -3};

        int opcion;

        do {
            System.out.println("\n=== MENÚ ===");
            System.out.println("1. Probar ordenamientos");
            System.out.println("2. Salir");
            System.out.print("Elige una opción: ");
            opcion = input.nextInt();

            if (opcion == 1) {

                System.out.print("Inserción ascendente? (true/false): ");
                boolean insercionAsc = input.nextBoolean();

                System.out.print("Shell ascendente? (true/false): ");
                boolean shellAsc = input.nextBoolean();

                System.out.println("\nArreglo original:");
                mostrar(datos);

                // Ejecutar ambos algoritmos
                Insercion.ordenar(datos, insercionAsc);
                Shell.ordenar(datos, shellAsc);

            } else if (opcion != 2) {
                System.out.println("Opción no válida.");
            }

        } while (opcion != 2);

        System.out.println("Programa finalizado.");
        input.close();
    }

    private static void mostrar(int[] arr) {
        for (int n : arr) {
            System.out.printf("%5d", n);
        }
        System.out.println();
    }
}
