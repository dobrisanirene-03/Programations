/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ARRAYS;

/**
 *
 * @author Usuario
 */import java.util.Arrays;
import java.util.Scanner;

public class Ej4 {

    public static int[] filtraCon7(int x[]) {
        int contador = 0;

        for (int i = 0; i < x.length; i++) {
            if (String.valueOf(Math.abs(x[i])).contains("7")) {
                contador++;
            }
        }

        if (contador == 0) {
            return new int[]{-1};
        }

        int[] resultado = new int[contador];
        int pos = 0;

        for (int i = 0; i < x.length; i++) {
            if (String.valueOf(Math.abs(x[i])).contains("7")) {
                resultado[pos] = x[i];
                pos++;
            }
        }

        return resultado;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos números quieres introducir en el array?: ");
        int tamano = sc.nextInt();

        int[] x = new int[tamano];
        for (int i = 0; i < x.length; i++) {
            System.out.print("Introduce el elemento " + (i + 1) + ": ");
            x[i] = sc.nextInt();
        }

        int[] filtrados = filtraCon7(x);

        System.out.println("Array original: " + Arrays.toString(x));
        System.out.println("Números con 7:  " + Arrays.toString(filtrados));

        sc.close();
    }
}
