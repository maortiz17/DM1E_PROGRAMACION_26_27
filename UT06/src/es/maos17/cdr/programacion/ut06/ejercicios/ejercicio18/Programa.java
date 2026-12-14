package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio18;

import java.util.Locale;
import java.util.Random;

import es.maos17.cdr.programacion.ut06.ejercicios.ejercicio17.instrumentos.*;
import net.datafaker.Faker;

public class Programa {

	private static final int NUM_TIPOS_INSTRUMENTOS = 12;
	private static final int NUM_INSTRUMENTOS = 20;

	private static Faker faker = new Faker(Locale.of("es"), new Random(5));

	public static void main(String[] args) {

		Instrumento[] instrumentos = crearInstrumentos(NUM_INSTRUMENTOS);

		afinarInstrumentos(instrumentos);
		tocarInstrumentos(instrumentos);
		Instrumento masDificil = buscarMasDificil(instrumentos);
		System.out.println("El instrumento más dificil es:");
		System.out.println(masDificil);

		System.out.println("== Instrumentos de viento de madera ==");
		mostrarInstrumentosViento(instrumentos, Material.MADERA);

		System.out.println("== Resumen cuerdas ==");
		mostrarResumenCuerdas(instrumentos);
	}

	private static Instrumento[] crearInstrumentos(int cuantos) {
		Instrumento[] instrumentos = new Instrumento[cuantos];
		for (int i = 0; i < instrumentos.length; i++) {
			instrumentos[i] = crearInstrumentoAleatorio();
		}
		return instrumentos;
	}

	private static void tocarInstrumentos(Instrumento[] instrumentos) {
		for (Instrumento instrumento : instrumentos) {
			instrumento.tocar();
		}
		for (Instrumento instrumento : instrumentos) {
			instrumento.parar();
		}
	}

	private static Instrumento buscarMasDificil(Instrumento[] instrumentos) {
		if (instrumentos.length == 0) {

			Instrumento masDificil = instrumentos[0];
			for (Instrumento instrumento : instrumentos) {
				if (instrumento.esMasDificil(masDificil)) {
					masDificil = instrumento;
				}
			}
			return masDificil;
		}
		return null;
	}

	private static void mostrarInstrumentos(Instrumento[] instrumentos) {
		for (Instrumento instrumento : instrumentos) {
			System.out.println(instrumento);
		}
	}

	private static Instrumento crearInstrumentoAleatorio() {
		switch (faker.random().nextInt(NUM_TIPOS_INSTRUMENTOS)) {
		case 0:
			return new Arpa(faker.name().fullName());
		case 1:
			return new Clarinete(faker.name().fullName());
		case 2:
			return new Flauta(faker.name().fullName());
		case 3:
			return new Guitarra(faker.name().fullName());
		case 4:
			return new Pandereta(faker.name().fullName());
		case 5:
			return new Piano(faker.name().fullName());
		case 6:
			return new Timbales(faker.name().fullName());
		case 7:
			return new Trompeta(faker.name().fullName());
		case 8:
			return new Tuba(faker.name().fullName());
		case 9:
			return new Violin(faker.name().fullName());
		case 10:
			return new Violoncelo(faker.name().fullName());
		default:
			return new Xilofono(faker.name().fullName());
		}
	}
	
	private static void afinarInstrumentos(Instrumento[] instrumentos) {
		for (Instrumento instrumento : instrumentos) {
			if (instrumento instanceof Afinable) {
				((Afinable) instrumento).afinar();	
			}
		}
	}
	
	private static void mostrarInstrumentosViento(Instrumento[] orquesta, Material material) {
		for (Instrumento instrumento : orquesta) {
			if (instrumento instanceof Viento) {
				if (((Viento) instrumento).getMaterial() == material) {
					System.out.println(instrumento);
				}
			}
		}
	}
	
	private static int contarAfinables(Instrumento[] orquesta) {
		int numAfinables = 0;
		for (Instrumento instrumento : orquesta) {
			if (instrumento instanceof Afinable) {
				numAfinables++;
			}
		}
		return numAfinables;
	}
	
	private static void mostrarResumenCuerdas(Instrumento[] orquesta) {
		int numFrotada = 0;
		int numPercutida = 0;
		int numPulsada = 0;
		for (Instrumento instrumento : orquesta) {
			if (instrumento instanceof Frotada) {
				numFrotada++;
			} else if (instrumento instanceof Percutida) {
				numPercutida++;
			} else {
				numPulsada++;
			}
		}
		System.out.println("Frotada: " + numFrotada + " instrumentos");
		System.out.println("Percutida: " + numPercutida + " instrumentos");
		System.out.println("Pulsada: " + numPulsada + " instrumentos");
		System.out.println("Total cuerda: " + (numFrotada + numPercutida + numPulsada) + " instrumentos");
	}		
}
