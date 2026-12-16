/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete1;

import java.util.Scanner;
import java.util.Locale;
/**
 *
 * @author reroes
 */
public class Ejemplo044 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Declarar y generar arreglos en Java
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        
        // arreglo de tipo entero
        int[] arreglo1 = new int[5];
        int suma = 0;
        String acumulador = "";
        // System.out.println(arreglo1.length);
        // arreglo1[2] = 1000;
        int valor;
        for (int i = 0; i < arreglo1.length; i++) {
            System.out.println("Ingresa un valor por favor:");
            valor = entrada.nextInt();
            if (valor < 18 || valor > 60){
                valor = 17;
            }
            arreglo1[i] = valor;
        }
        
        for (int i = 0; i < arreglo1.length; i++) {
            suma = suma + arreglo1[i];
            acumulador = String.format("%sSubíndice o Índice %d, "
                    + "con valor %d\n", 
                    acumulador,i, arreglo1[i]);
        }
        
        double promedio = (double) suma / arreglo1.length;
        /*
        Al colocar (double) antes de la variable suma estamos cambiando 
        temporalmente su tipo de variable de entero a decimal
        para que de ese modo la division nos salga como decimal.
        */
        acumulador = String.format("%sLa suma total es: %d\n"
                + "El promedio es: %.2f", 
                acumulador, suma, promedio);
        System.out.printf("%s\n", 
                acumulador);
        
    }

}
