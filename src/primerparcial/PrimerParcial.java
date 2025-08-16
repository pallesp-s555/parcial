/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package primerparcial;

import java.util.Scanner;

/**
 *
 * @author Jorge
 */
public class PrimerParcial {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       
        double costo,descuento,precioFinal;
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el costo del medicamento: ");
        costo = entrada.nextDouble();

         descuento = costo * 0.10;
         precioFinal = costo - descuento;

        System.out.println("Descuento aplicado: Q" + descuento);
        System.out.println("Precio final: Q" + precioFinal);
    }
}
    
    

