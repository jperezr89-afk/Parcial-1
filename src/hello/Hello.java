/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hello;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Hello {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
public class NotasAlumno {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int[] notas = new int[10];
            
            // Ingreso de notas
            for (int i = 0; i < notas.length; i++) {
                System.out.print("Ingrese la nota " + (i + 1) + ": ");
                notas[i] = sc.nextInt();
            }
            
            // Clasificación de notas
            for (int i = 0; i < notas.length; i++) {
                if (notas[i] >= 7) {
                    System.out.println("Nota " + notas[i] + " -> PROMOCIONADO");
                } else if (notas[i] >= 4) {
                    System.out.println("Nota " + notas[i] + " -> REGULAR");
                } else {
                    System.out.println("Nota " + notas[i] + " -> REPROBADO");
                }
            }
        }
    }
}
}