/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package primerparcial;

import java.util.Scanner;

/**
 *
 * @author Jorge
 */
public class num2 {
    public static void main(String[] args) {
    double suma = 0;
        int notas = 10;

        Scanner entrada = new Scanner(System.in);

        
        for (int i = 1; i <= notas; i++) {
            System.out.print("Ingrese la nota " + i + ": ");
            double nota = entrada.nextDouble();
            suma += nota;
        }

        double promedio = suma / notas;
        System.out.println("El promedio es: " + promedio);

        if (promedio > 7) {
            System.out.println("PROMOCIONADO");
        } else if (promedio >= 4 && promedio < 7) {
            System.out.println("REGULAR");
        } else {
            System.out.println("REPROBADO");
        }
    }
    
}
