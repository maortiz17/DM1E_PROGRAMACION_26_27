package es.maos17.cdr.programacion.ut04.ejercicios.arrays2d.ejercicio07;

import java.util.Scanner;

public class Teclado {
    private static final Scanner sc = new Scanner(System.in);
    
    private Teclado() {};

    public static int leerCoordenada(String mensaje, char min, char max) {
    	while (true) {
            System.out.print(mensaje);
            String entrada = sc.nextLine().trim().toUpperCase();
            if (entrada.length() == 1) {
                char letra = entrada.charAt(0);
                if (letra >= min && letra <= max) {
                    return letra - min;
                }
            }
            System.out.printf("Entrada no válida. Debe ser un carácter entre %c y %c.\n", min, max);
        }
    }
}