public class Shell {

    public static int[] ordenar(int[] array, boolean ascendente) {

        int[] datos = array.clone();

        int comparaciones = 0;
        int movimientos = 0;
        int iteraciones = 0;

        System.out.println("\n--- SHELL SORT ---\n");
        imprimirArreglo("Inicio", datos);

        int n = datos.length;

        // Reducimos el gap poco a poco
        for (int gap = n / 2; gap > 0; gap /= 2) {

            System.out.println("\nGap actual: " + gap);

            for (int i = gap; i < n; i++) {

                int valorActual = datos[i];
                int posicion = i;

                while (posicion >= gap) {

                    comparaciones++;

                    boolean debeMover =
                        ascendente
                            ? datos[posicion - gap] > valorActual
                            : datos[posicion - gap] < valorActual;

                    if (!debeMover) break;

                    datos[posicion] = datos[posicion - gap];
                    posicion -= gap;

                    movimientos++;
                }

                datos[posicion] = valorActual;
                iteraciones++;

                imprimirArreglo("Paso", datos);
            }
        }

        System.out.println("\n--- RESULTADO FINAL ---");
        imprimirArreglo("Final", datos);

        System.out.println("\nResumen:");
        System.out.println("Comparaciones: " + comparaciones);
        System.out.println("Movimientos: " + movimientos);
        System.out.println("Iteraciones: " + iteraciones);

        return new int[]{comparaciones, movimientos, iteraciones};
    }

    private static void imprimirArreglo(String etiqueta, int[] arr) {
        System.out.printf("%-8s", etiqueta);
        for (int num : arr) {
            System.out.printf("%5d", num);
        }
        System.out.println();
    }
}
