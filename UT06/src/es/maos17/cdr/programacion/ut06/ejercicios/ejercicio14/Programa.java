package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio14;

import java.util.Arrays;
import java.util.Locale;

import net.datafaker.Faker;

public class Programa {

	private static final int CANTIDAD = 20;
	
	public static void main(String[] args) {
		Faker faker = new Faker(Locale.of("es"));
		String[] nombres = new String[CANTIDAD];
		
		for (int i = 0; i < nombres.length; i++) {
			nombres[i] = faker.name().firstName() + " " + faker.name().lastName();
		}
		System.out.println("Antes de ordenar");
		System.out.println(Arrays.toString(nombres));
		
		Arrays.sort(nombres);
		
		System.out.println("Después de ordenar");
		System.out.println(Arrays.toString(nombres));
	}
}
