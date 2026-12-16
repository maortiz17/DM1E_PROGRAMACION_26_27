package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio22.programa;

import java.util.Scanner;

import es.maos17.cdr.programacion.ut06.ejercicios.ejercicio22.clases.Categoria;
import es.maos17.cdr.programacion.ut06.ejercicios.ejercicio22.clases.Pelicula;
import es.maos17.cdr.programacion.ut06.ejercicios.ejercicio22.clases.Sala;
import es.maos17.cdr.programacion.ut06.ejercicios.ejercicio22.clases.SalaNoNumerada;
import es.maos17.cdr.programacion.ut06.ejercicios.ejercicio22.clases.SalaNumerada;
import es.maos17.cdr.programacion.ut06.ejercicios.ejercicio22.utilidades.EntradaDatos;

public class Programa {

	private static final int MIN_SALAS = 1;
	private static final int MAX_SALAS = 5;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Sala[] salas = configurarSalas(sc);

		int opcion;
		do {
			mostrarMenu();
			opcion = EntradaDatos.leerEntero(sc, "Seleccione una opción: ", 1, 4);

			switch (opcion) {
			case 1 -> listarSalas(salas);
			case 2 -> venderEntradas(salas, sc);
			case 3 -> cambiarPelicula(salas, sc);
			case 4 -> System.out.println("Saliendo de la aplicación...");
			}
		} while (opcion != 4);

		sc.close();
	}

	private static Sala[] configurarSalas(Scanner sc) {
		System.out.println("=== CONFIGURACIÓN INICIAL DEL CINE ===");
		int numSalas = EntradaDatos.leerEntero(sc,
				String.format("Número de salas (%d-%d): ", MIN_SALAS, MAX_SALAS),
				MIN_SALAS, MAX_SALAS);

		Sala[] salas = new Sala[numSalas];

		for (int i = 0; i < salas.length; i++) {
			int numeroSala = i + 1;
			System.out.printf("\n--- Configuración Sala %d ---\n", numeroSala);
			int tipo = EntradaDatos.leerEntero(sc, "Tipo de sala (1. No numerada | 2. Numerada): ", 1, 2);
			Pelicula pelicula = leerPelicula(sc);

			if (tipo == 1) {
				int aforo = EntradaDatos.leerEntero(sc, "Aforo total de la sala: ", 1, Integer.MAX_VALUE);
				salas[i] = new SalaNoNumerada(numeroSala, pelicula, aforo);
			} else {
				int filas = EntradaDatos.leerEntero(sc, "Número de filas: ", 1, Integer.MAX_VALUE);
				int butacasPorFila = EntradaDatos.leerEntero(sc, "Butacas por fila: ", 1, Integer.MAX_VALUE);
				salas[i] = new SalaNumerada(numeroSala, pelicula, filas, butacasPorFila);
			}
		}
		return salas;
	}

	private static Pelicula leerPelicula(Scanner sc) {
		String titulo = EntradaDatos.leerTextoNoVacio(sc, "Título de la película: ");
		int duracion = EntradaDatos.leerEntero(sc, "Duración (minutos): ", 1, Integer.MAX_VALUE);

		Categoria[] categorias = Categoria.values();
		System.out.println("Categorías disponibles:");
		for (int i = 0; i < categorias.length; i++) {
			System.out.printf("  %d. %s\n", i + 1, categorias[i]);
		}
		int opcionCat = EntradaDatos.leerEntero(sc, "Elija categoría: ", 1, categorias.length);

		return new Pelicula(titulo, duracion, categorias[opcionCat - 1]);
	}

	private static void mostrarMenu() {
		System.out.println("\n=== GESTIÓN DE CINE MULTISALA ===");
		System.out.println("1. Listar salas");
		System.out.println("2. Vender entradas");
		System.out.println("3. Cambiar película");
		System.out.println("4. Salir");
	}

	private static void listarSalas(Sala[] salas) {
		System.out.println("\n--- ESTADO DE LAS SALAS ---");
		for (Sala sala : salas) {
			System.out.println(sala);
		}
	}

	private static void venderEntradas(Sala[] salas, Scanner sc) {
		int numSala = EntradaDatos.leerEntero(sc,
				String.format("Seleccione sala (1-%d): ", salas.length),
				1, salas.length);

		Sala sala = salas[numSala - 1];
		System.out.println(sala);

		if (sala.getEntradasDisponibles() == 0) {
			System.out.println("La sala está completa. No quedan entradas disponibles.");
			return;
		}

		if (sala instanceof SalaNoNumerada salaNoNumerada) {
			int cantidad = EntradaDatos.leerEntero(sc, "Número de entradas: ", 1, Integer.MAX_VALUE);

			if (salaNoNumerada.venderEntradas(cantidad)) {
				System.out.println("\n--- VENTA CONFIRMADA ---");
				System.out.printf("Sala %d | Película: %s | Entradas adquiridas: %d\n",
						salaNoNumerada.getNumero(),
						salaNoNumerada.getPelicula().getTitulo(),
						cantidad);
			} else {
				System.out.println("Error: No hay suficientes entradas disponibles en la sala.");
			}

		} else if (sala instanceof SalaNumerada salaNumerada) {
			mostrarMapaSala(salaNumerada);

			int cantidad = EntradaDatos.leerEntero(sc, "Número de entradas: ", 1, Integer.MAX_VALUE);
			int fila = EntradaDatos.leerEntero(sc, "Fila inicial: ", 1, salaNumerada.getFilas());
			int butaca = EntradaDatos.leerEntero(sc, "Butaca inicial: ", 1, salaNumerada.getButacasPorFila());

			int[][] asignadas = salaNumerada.venderEntradas(fila, butaca, cantidad);

			if (asignadas != null) {
				System.out.println("\n--- ENTRADAS EMITIDAS ---");
				String titulo = salaNumerada.getPelicula().getTitulo();
				for (int[] asiento : asignadas) {
					System.out.printf("Sala %d | Película: %s | Fila: %d - Butaca: %d\n",
							salaNumerada.getNumero(), titulo, asiento[0], asiento[1]);
				}
			} else {
				System.out.println("Error: No hay suficientes butacas libres a partir de esa posición.");
			}
		}
	}

	private static void mostrarMapaSala(SalaNumerada sala) {
		System.out.printf("\n---- PANTALLA (Sala %d) ----\n", sala.getNumero());
		boolean[][] butacas = sala.getButacas();
		for (int i = 0; i < butacas.length; i++) {
			System.out.printf("Fila %02d: ", i + 1);
			for (int j = 0; j < butacas[i].length; j++) {
				System.out.print(butacas[i][j] ? "[O]" : "[L]");
			}
			System.out.println();
		}
		System.out.println();
	}

	private static void cambiarPelicula(Sala[] salas, Scanner sc) {
		int numSala = EntradaDatos.leerEntero(sc,
				String.format("Seleccione sala (1-%d): ", salas.length),
				1, salas.length);

		Sala sala = salas[numSala - 1];
		System.out.println("Película actual: " + sala.getPelicula());

		Pelicula nuevaPelicula = leerPelicula(sc);
		sala.setPelicula(nuevaPelicula);
		System.out.println("Película actualizada y sala reiniciada correctamente.");
	}
}