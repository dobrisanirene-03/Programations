/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ARRAYS;

/**
 *
 * @author Usuario
 */
import java.util.Arrays;
import java.util.Scanner;
public class Ej2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] mesas = new int[10];

        // Carga inicial aleatoria entre 0 y 4 comensales por mesa
        for (int i = 0; i < mesas.length; i++) {
            mesas[i] = (int) (Math.random() * 5);
        }

        // Ejemplo de uso de la clase Arrays para ver el array en una línea:
        System.out.println("Estado inicial del array: " + Arrays.toString(mesas));

        int clientes;
        do {
            System.out.println("+----------+----+----+----+----+----+----+----+----+----+----+");
            System.out.print("|Mesa no   |");
            for (int i = 0; i < mesas.length; i++) {
                System.out.printf(" %2d |", (i + 1));
            }
            System.out.println();
            System.out.println("+----------+----+----+----+----+----+----+----+----+----+----+");
            System.out.print("|Ocupación |");
            for (int i = 0; i < mesas.length; i++) {
                System.out.printf(" %2d |", mesas[i]);
            }
            System.out.println();
            System.out.println("+----------+----+----+----+----+----+----+----+----+----+----+");

            System.out.print("\n¿Cuántos son? (Introduzca -1 para salir del programa): ");
            clientes = sc.nextInt();

            if (clientes == -1) {
                System.out.println("Gracias. Hasta pronto.");
            } else if (clientes > 4) {
                System.out.println("Lo siento, no admitimos grupos de " + clientes + ", haga grupos de 4 personas como máximo e intente de nuevo.");
            } else if (clientes >= 1) {
                int mesaAsignada = -1;

                // 1. Buscar la primera mesa libre (0 personas)
                for (int i = 0; i < mesas.length && mesaAsignada == -1; i++) {
                    if (mesas[i] == 0) {
                        mesaAsignada = i;
                    }
                }

                if (mesaAsignada != -1) {
                    mesas[mesaAsignada] = clientes;
                    System.out.println("Por favor, siéntense en la mesa número " + (mesaAsignada + 1) + ".");
                } else {
                    // 2. Buscar hueco compartiendo mesa (ocupación + clientes <= 4)
                    for (int i = 0; i < mesas.length && mesaAsignada == -1; i++) {
                        if (mesas[i] + clientes <= 4) {
                            mesaAsignada = i;
                        }
                    }

                    if (mesaAsignada != -1) {
                        mesas[mesaAsignada] += clientes;
                        System.out.println("Tendrán que compartir mesa. Por favor, siéntense en la mesa número " + (mesaAsignada + 1) + ".");
                    } else {
                        System.out.println("Lo siento, en estos momentos no queda sitio.");
                    }
                }
            }
        } while (clientes != -1);

        sc.close();
    }
}