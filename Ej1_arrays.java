/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ARRAYS;

/**
 *
 * @author Usuario
 */
import java.util.Arrays;
import java.util.Scanner;

public class Ej1_arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[] letrasDni = {
            'T', 'R', 'W', 'A', 'G', 'M', 'Y', 'F', 'P', 'D', 'X', 'B', 'N', 'J', 'Z', 'S', 'Q', 'V', 'H', 'L', 'C', 'K', 'E'
        };

        System.out.print("¿Cuantos DNI quieres calcular?: ");
        int cantidad = sc.nextInt();

        int[] numerosDni = new int[cantidad];
        char[] letrasCalculadas = new char[cantidad];

        for (int n = 0; n < cantidad; n++) {
            int numeroDni;
            do {
                System.out.print("Introduce el numero de DNI " + (n + 1) + " (sin letra): ");
                numeroDni = sc.nextInt();

                if (numeroDni < 0) {
                    System.out.println("El numero de DNI debe ser positivo.");
                }
            } while (numeroDni < 0);

            int resto = numeroDni % 23;
            char letraEncontrada = ' ';

            for (int i = 0; i < letrasDni.length; i++) {
                if (i == resto) {
                    letraEncontrada = letrasDni[i];
                }
            }

            numerosDni[n] = numeroDni;
            letrasCalculadas[n] = letraEncontrada;

            System.out.println("DNI completo: " + numeroDni + "-" + letraEncontrada);
        }

        // Copia del array de números usando la clase Arrays
        int[] copiaNumeros = Arrays.copyOf(numerosDni, numerosDni.length);

        System.out.println("\n--- Resumen de arrays ---");
        System.out.println("Tabla de letras (0-22): " + Arrays.toString(letrasDni));
        System.out.println("Numeros introducidos:   " + Arrays.toString(copiaNumeros));
        System.out.println("Letras obtenidas:       " + Arrays.toString(letrasCalculadas));

        sc.close();
    }
}
