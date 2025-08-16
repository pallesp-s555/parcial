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
public class NewClass {
    public static void main(String[] args) {
        
        int contador100a300 = 0;
        int contadorMayor300 = 0;
        double totalSueldos = 0;

        
        
        Scanner entrada = new Scanner(System.in);
        
       
        System.out.print("Ingrese el numero de empleados para leer sueldos : ");
        int numEmpleados = entrada.nextInt();

        

        for (int i = 1; i <= numEmpleados; i++) {
            
            System.out.print("Ingrese el sueldo del empleado " + i + ": ");
            double sueldo = entrada.nextDouble();

            if (sueldo >= 100 && sueldo <= 300) {
                
                
                contador100a300++;
                
            } else if (sueldo > 300) {
                contadorMayor300++;
            }
            totalSueldos += sueldo;
        }

        System.out.println("Empleados con sueldo entre Q100 y Q300: " + contador100a300);
        System.out.println("Empleados con sueldo mayor a Q300: " + contadorMayor300);
        System.out.println("Gasto total de la empresa en sueldos: Q" + totalSueldos);
    }
}
