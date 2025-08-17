/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Scanner;


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int numero = sc.nextInt();
        System.out.println("Número ingresado: " + numero);

        if (numero == -1) {
            System.out.print("Ingrese el valor del producto: ");
            double valor = sc.nextDouble();
            double descuento = valor * 0.30;
            double valorFinal = valor - descuento;
            System.out.println("Valor final = " + valorFinal + " (Valor - Descuento)");
        }

}


