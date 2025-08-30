
import java.util.Scanner;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Usuario
 */
public class NewClass3 {
    
    int i,numero;
    String pregunta;
    Scaner lector=new Scaner(System.in);
    @SuppressWarnings("unused")
    int[] Sueldo = new int[10];
    //Ingrese 10 Calificaciones
      
      for.(i=0;i<10;i++){  
      sueldo.[i]=lector.nextInt();
      }
      System.out.println("El quinto valor es"+sueldo[4]);
      System.out.println("El Ultimo valor es"+sueldo[9]);
      System.out.println("El Octavo valor es"+sueldo[7]);
      
      for.(i=9;i>=0;i--){
      System.out.println(sueldo[i]);
}
      do.{
          System.out.println("¿Que nota deseas ver");
          numero=lector.nextInt();
          acumulador=acumulador+sueldo[numero-1];
          acumulador++;
          System.out.println("La nota el la posición" +numero+" es "+sueldo[numero-1] );
          System.out.println("¿Deseas seguir viendo calificaciones?");
          pregunta=lector() .toUpperCase();
        }while.(Pregunta.equals ("SI"));

}
