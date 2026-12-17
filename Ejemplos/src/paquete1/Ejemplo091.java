/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete1;

import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejemplo091 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Declarar y generar arreglos en Java
        
        // Se declara un arreglo de tipo double, llamado promedios
        double[] promedios =  {8.1, 9, 9.5, 10, 9.9};
        String[] estudiantes = {"Luis", "Ana", "Mónica", "José", "Juan"};
        String[] carreras = {"Enfermeria", "Civil", "Artes", "Computación",
            "Bioquimica"};
        String[] ciclos = {"Ciclo 1", "Ciclo 5", "Ciclo 3", "Ciclo 6",
            "Ciclo 7"};
        
        String mensajeFinal = ""; // variable que acumula un reporte final
        // Se hace uso del ciclo repetitivo for para recorrer los arreglos
        // y presentar los valore de las posiciones
        
        for (int i = 0; i < promedios.length; i++) { // estudiantes.length 
            mensajeFinal = String.format("%sEstudiante: %s - promedio: %.4f"
                    + " - Carrera: %s - %s\n", 
                    mensajeFinal,
                    estudiantes[i].toUpperCase(),
                    promedios[i], carreras[i], ciclos[i]);
        }
        
        System.out.printf("%s\n", mensajeFinal);
        /*
        
        Estudiante:LUIS - promedio: 8,1000
        Estudiante:ANA - promedio: 9,0000   
        Estudiante:MÓNICA - promedio: 9,5000
        Estudiante:JOSÉ - promedio: 10,0000
        Estudiante:JUAN - promedio: 9,9000
        */
    }

}
