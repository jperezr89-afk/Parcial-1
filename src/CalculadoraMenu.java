
import java.util.Scanner;

public class CalculadoraMenu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        char continuar;

        do {
            System.out.println("===== MENÚ PRINCIPAL =====");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicación");
            System.out.println("4. División");
            System.out.println("5. Potencia");
            System.out.print("Selecciona una opción: ");
            opcion = sc.nextInt();

            double num1, num2, resultado = 0;

            System.out.print("Ingresa el primer número: ");
            num1 = sc.nextDouble();
            System.out.print("Ingresa el segundo número: ");
            num2 = sc.nextDouble();

            switch (opcion) {
                case 1 -> {
                    resultado = num1 + num2;
                    System.out.println("Resultado de la suma: " + resultado);
                }
                case 2 -> {
                    resultado = num1 - num2;
                    System.out.println("Resultado de la resta: " + resultado);
                }
                case 3 -> {
                    resultado = num1 * num2;
                    System.out.println("Resultado de la multiplicación: " + resultado);
                }
                case 4 -> {
                    if (num2 != 0) {
                        resultado = num1 / num2;
                        System.out.println("Resultado de la división: " + resultado);
                    } else {
                        System.out.println("Error: No se puede dividir entre 0.");
                    }
                }
                case 5 -> {
                    resultado = Math.pow(num1, num2);
                    System.out.println("Resultado de la potencia: " + resultado);
                }
                default ->
                    System.out.println("Opción no válida.");
            }

            System.out.print("\n¿Deseas continuar? (s/n): ");
            continuar = sc.next().charAt(0);

        } while (continuar == 's' || continuar == 'S');

        System.out.println("¡Gracias por usar la calculadora!");
        sc.close();
    }
}
