package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio23.programa;

import java.util.Scanner;

import es.maos17.cdr.programacion.ut06.ejercicios.ejercicio23.clases.IEncriptable;
import es.maos17.cdr.programacion.ut06.ejercicios.ejercicio23.clases.Mensaje;
import es.maos17.cdr.programacion.ut06.ejercicios.ejercicio23.clases.MensajeEncriptado;
import es.maos17.cdr.programacion.ut06.ejercicios.ejercicio23.clases.MensajeNormal;
import es.maos17.cdr.programacion.ut06.ejercicios.ejercicio23.utilidades.EntradaDatos;

public class Mensajeria {

	private static final int MAX_MENSAJES = 10;

	private static Mensaje[] tablon = new Mensaje[MAX_MENSAJES];
	private static int numMensajes = 0;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int opcion;
		do {
			mostrarMenu();
			opcion = EntradaDatos.leerEntero(sc, "Seleccione una opción: ", 1, 7);

			switch (opcion) {
			case 1 -> listarTodos();
			case 2 -> mostrarMensajesNormales();
			case 3 -> mostrarMensajesEncriptados();
			case 4 -> anadirMensaje(sc);
			case 5 -> desencriptarMensaje(sc);
			case 6 -> eliminarMensaje(sc);
			case 7 -> System.out.println("Saliendo de la aplicación...");
			}
		} while (opcion != 7);

		sc.close();
	}

	private static void mostrarMenu() {
		System.out.println("\n=== TABLÓN DE MENSAJES ===");
		System.out.println("1. Listar todos los mensajes");
		System.out.println("2. Mostrar mensajes normales");
		System.out.println("3. Mostrar mensajes encriptados");
		System.out.println("4. Añadir mensaje");
		System.out.println("5. Desencriptar mensaje");
		System.out.println("6. Eliminar mensaje");
		System.out.println("7. Salir");
	}

	private static void listarTodos() {
		if (numMensajes == 0) {
			System.out.println("El tablón está vacío.");
			return;
		}
		System.out.println("\n--- TODOS LOS MENSAJES ---");
		for (int i = 0; i < numMensajes; i++) {
			System.out.println(tablon[i]);
		}
	}

	private static void mostrarMensajesNormales() {
		boolean hayNormales = false;
		System.out.println("\n--- MENSAJES NORMALES ---");
		for (int i = 0; i < numMensajes; i++) {
			if (tablon[i] instanceof MensajeNormal) {
				System.out.println(tablon[i]);
				hayNormales = true;
			}
		}
		if (!hayNormales) {
			System.out.println("No hay mensajes normales en el tablón.");
		}
	}

	private static void mostrarMensajesEncriptados() {
		boolean hayEncriptados = false;
		System.out.println("\n--- MENSAJES ENCRIPTADOS ---");
		for (int i = 0; i < numMensajes; i++) {
			if (tablon[i] instanceof MensajeEncriptado) {
				System.out.println(tablon[i]);
				hayEncriptados = true;
			}
		}
		if (!hayEncriptados) {
			System.out.println("No hay mensajes encriptados en el tablón.");
		}
	}

	private static void anadirMensaje(Scanner sc) {
		int tipo = EntradaDatos.leerEntero(sc, "Tipo de mensaje (1. Normal | 2. Encriptado): ", 1, 2);
		String texto = EntradaDatos.leerTextoNoVacio(sc, "Texto del mensaje: ");

		Mensaje nuevoMensaje;
		if (tipo == 1) {
			nuevoMensaje = new MensajeNormal(numMensajes + 1, texto);
		} else {
			int codigoSecreto = EntradaDatos.leerEntero(sc, "Código secreto numérico: ");
			nuevoMensaje = new MensajeEncriptado(numMensajes + 1, texto, codigoSecreto);
		}

		if (numMensajes < tablon.length) {
			tablon[numMensajes] = nuevoMensaje;
			numMensajes++;
		} else {
			// Política FIFO: desplazamos a la izquierda eliminando el más antiguo
			for (int i = 0; i < tablon.length - 1; i++) {
				tablon[i] = tablon[i + 1];
			}
			tablon[tablon.length - 1] = nuevoMensaje;
			reordenarCodigos();
		}

		System.out.println("Mensaje añadido correctamente con código " + nuevoMensaje.getCodigo() + ".");
	}

	private static void desencriptarMensaje(Scanner sc) {
		if (numMensajes == 0) {
			System.out.println("El tablón está vacío.");
			return;
		}

		int codigo = EntradaDatos.leerEntero(sc, "Código del mensaje a desencriptar: ");
		int indice = buscarIndicePorCodigo(codigo);

		if (indice == -1) {
			System.out.println("No existe ningún mensaje con ese código.");
			return;
		}

		Mensaje mensaje = tablon[indice];
		if (mensaje instanceof IEncriptable encriptable) {
			int codigoSecreto = EntradaDatos.leerEntero(sc, "Introduzca el código secreto: ");
			System.out.println("Mensaje desencriptado: " + encriptable.desencriptar(codigoSecreto));
		} else {
			System.out.println("El mensaje indicado no está encriptado.");
		}
	}

	private static void eliminarMensaje(Scanner sc) {
		if (numMensajes == 0) {
			System.out.println("El tablón está vacío.");
			return;
		}

		int codigo = EntradaDatos.leerEntero(sc, "Código del mensaje a eliminar: ");
		int indice = buscarIndicePorCodigo(codigo);

		if (indice == -1) {
			System.out.println("No existe ningún mensaje con ese código.");
			return;
		}

		// Cubrimos el hueco desplazando los mensajes posteriores hacia la izquierda
		for (int i = indice; i < numMensajes - 1; i++) {
			tablon[i] = tablon[i + 1];
		}
		tablon[numMensajes - 1] = null;
		numMensajes--;

		reordenarCodigos();
		System.out.println("Mensaje eliminado y códigos reorganizados.");
	}

	private static int buscarIndicePorCodigo(int codigo) {
		for (int i = 0; i < numMensajes; i++) {
			if (tablon[i].getCodigo() == codigo) {
				return i;
			}
		}
		return -1;
	}

	private static void reordenarCodigos() {
		for (int i = 0; i < numMensajes; i++) {
			tablon[i].setCodigo(i + 1);
		}
	}
}