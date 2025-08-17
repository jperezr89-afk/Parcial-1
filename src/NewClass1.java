
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Usuario
 */
public class NewClass1 {
      public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de empleados: ");
        int n = sc.nextInt();

        double totalSueldos = 0;
        int menosDe300 = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese sueldo del empleado " + (i + 1) + ": ");
            double sueldo = sc.nextDouble();

            if (sueldo < 100 || sueldo > 500) {
                System.out.println("⚠ Sueldo fuera del rango permitido (Q100 - Q500). Intente de nuevo.");
                i--;
                continue;
            }

            totalSueldos += sueldo;
            if (sueldo < 300) {
                menosDe300++;
            }
        }

        System.out.println("Cantidad de empleados con sueldo < Q300: " + menosDe300);
        System.out.println("Total que gasta la empresa en sueldos: Q" + totalSueldos);

    }  
}

