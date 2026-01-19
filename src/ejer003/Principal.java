

package ejer003;
//Pedir al usuario su año de nacimiento y el año actual
// Y calcular su edad

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        //Entrada de datos
        System.out.println("¿En qué año naciste?: ");
        int nacimiento = teclado.nextInt();
        System.out.println("¿En qué año estamos: ");
        int actual = teclado.nextInt();
        
        //Algoritmo
        int edad = actual - nacimiento;
        //Salida de datos
        System.out.println("Tienes "+ edad + " años");
    }
    
}

