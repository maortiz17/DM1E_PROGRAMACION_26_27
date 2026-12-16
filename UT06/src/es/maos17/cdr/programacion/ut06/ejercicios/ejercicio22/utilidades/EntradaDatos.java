package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio22.utilidades;

import java.util.Scanner;

public final class EntradaDatos {

	private EntradaDatos() {
	}

	public static int leerEntero(Scanner sc, String mensaje, int min, int max) {
		int numero;
		do {
			System.out.print(mensaje);
			numero = Integer.parseInt(sc.nextLine().trim());
			if (numero < min || numero > max) {
				System.out.printf("El valor debe estar entre %d y %d.\n", min, max);
			}
		} while (numero < min || numero > max);
		return numero;
	}

	public static String leerTextoNoVacio(Scanner sc, String mensaje) {
		String texto;
		do {
			System.out.print(mensaje);
			texto = sc.nextLine().trim();
			if (texto.isEmpty()) {
				System.out.println("El texto no puede estar vacío.");
			}
		} while (texto.isEmpty());
		return texto;
	}
}