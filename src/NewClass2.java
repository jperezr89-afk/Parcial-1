
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Usuario
 */
public class NewClass2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el precio del medicamento: ");
        double precio = sc.nextDouble();

        double descuento = precio * 0.10;
        double precioFinal = precio - descuento;

        System.out.println("Descuento aplicado: Q" + descuento);
        System.out.println("Precio final a pagar: Q" + precioFinal);

}
}

