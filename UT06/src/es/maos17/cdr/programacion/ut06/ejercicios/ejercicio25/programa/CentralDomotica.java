package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio25.programa;

import es.maos17.cdr.programacion.ut06.ejercicios.ejercicio25.clases.*;

public class CentralDomotica {

	private static final String RED_WIFI = "Casa_5G";
	private static final int HORA_ENCENDIDO = 8;

	public static void main(String[] args) {
		Lavadora lavadora = new Lavadora("Bosch", 2000, 8.5);
		Frigorifico frigorifico = new Frigorifico("Samsung", 350, 4);
		BombillaInteligente bombilla = new BombillaInteligente("Salón", false, 80);
		PersianaMotorizada persiana = new PersianaMotorizada("Dormitorio", 0);

		// 1. Dispositivos con conectividad Wi-Fi
		ConectableWifi[] dispositivosWifi = { lavadora, frigorifico, bombilla };

		System.out.println("=== CONEXIÓN A RED WI-FI ===");
		for (ConectableWifi dispositivo : dispositivosWifi) {
			dispositivo.conectarWifi(RED_WIFI);
			System.out.printf("%s | Conectado: %s\n",
					dispositivo, dispositivo.estaConectado() ? "Sí" : "No");
		}

		// 2. Dispositivos con programación horaria
		Programable[] dispositivosProgramables = { lavadora, bombilla, persiana };

		System.out.println("\n=== PROGRAMACIÓN HORARIA ===");
		for (Programable dispositivo : dispositivosProgramables) {
			dispositivo.programarEncendido(HORA_ENCENDIDO);
			System.out.printf("%s | %s\n",
					dispositivo, dispositivo.obtenerProgramacion());
		}

		// 3. Diagnóstico combinado (Wi-Fi + Pattern Matching para Programable)
		diagnosticarWifi(dispositivosWifi);
	}

	public static void diagnosticarWifi(ConectableWifi[] lista) {
		System.out.println("\n=== DIAGNÓSTICO DE DISPOSITIVOS WI-FI ===");
		for (ConectableWifi dispositivo : lista) {
			if (dispositivo != null) {
				System.out.println("Dispositivo: " + dispositivo);
				System.out.println("  - Estado Wi-Fi: " + (dispositivo.estaConectado() ? "Conectado" : "Desconectado"));

				if (dispositivo instanceof Programable programable) {
					System.out.println("  - Capacidad adicional: Programable (" + programable.obtenerProgramacion() + ")");
				}
			}
		}
	}
}
