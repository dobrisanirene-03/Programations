/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ARRAYS;

/**
 *
 * @author Usuario
 */
import java.util.Scanner;
public class Clonation {
    public static void main(String[] args) {
        Scanner sr = new Scanner(System.in);

        char[] letrasDni = {
            'T', 'R', 'W', 'A', 'G', 'M', 'Y', 'F', 'P', 'D', 'X', 'B',
            'N', 'J', 'Z', 'S', 'Q', 'V', 'H', 'L', 'C', 'K', 'E'
        };

        int numeroDni;
        do {
            System.out.print("Introduce el número de DNI (sin letra): ");
            numeroDni = sr.nextInt();

            if (numeroDni < 0) {
                System.out.println("El número de DNI debe ser positivo.");
            }
        } while (numeroDni < 0);

        int resto = numeroDni % 23;
        char letraEncontrada = ' ';

        for (int i = 0; i < letrasDni.length; i++) {
            if (i == resto) {
                letraEncontrada = letrasDni[i];
            }
        }

        System.out.println("DNI completo: " + numeroDni + "-" + letraEncontrada);

        sr.close();
    }
}