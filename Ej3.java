/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ARRAYS;

/**
 *
 * @author Usuario
 */
import java.util.Scanner;

public class Ej3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[4][5];
        int[] sumaFilas = new int[4];
        int[] sumaColumnas = new int[5];
        int sumaTotal = 0;

        for (int f = 0; f < matriz.length; f++) {
            for (int c = 0; c < matriz[f].length; c++) {
                System.out.print("Introduce el número para fila " + (f + 1) + ", columna " + (c + 1) + ": ");
                matriz[f][c] = sc.nextInt();
                sumaFilas[f] += matriz[f][c];
                sumaColumnas[c] += matriz[f][c];
                sumaTotal += matriz[f][c];
            }
        }

        System.out.println("\n--- Tabla con sumas parciales y total ---");
        for (int f = 0; f < matriz.length; f++) {
            for (int c = 0; c < matriz[f].length; c++) {
                System.out.printf("%6d", matriz[f][c]);
            }
            System.out.printf(" | %6d%n", sumaFilas[f]);
        }

        System.out.println("--------------------------------------");
        for (int c = 0; c < sumaColumnas.length; c++) {
            System.out.printf("%6d", sumaColumnas[c]);
        }
        System.out.printf(" | %6d%n", sumaTotal);

        sc.close();
    }
}
