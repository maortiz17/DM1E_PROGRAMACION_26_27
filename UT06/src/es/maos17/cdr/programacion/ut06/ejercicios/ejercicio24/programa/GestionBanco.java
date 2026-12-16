package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio24.programa;

import java.util.Locale;
import java.util.Random;

import es.maos17.cdr.programacion.ut06.ejercicios.ejercicio24.clases.*;
import net.datafaker.Faker;

public class GestionBanco {

	private static final int NUM_CUENTAS = 10;

	private static Random rnd = new Random();
	private static Faker faker = new Faker(Locale.of("es"));
	
	public static void main(String[] args) {
		CuentaBancaria[] cuentas = new CuentaBancaria[NUM_CUENTAS];
		
		for (int i = 0; i < NUM_CUENTAS; i++) {
			cuentas[i] = crearCuenta();
		}
		
		mostrarCuentas(cuentas);
		
		System.out.println("==RESUMEN CUENTAS CORRIENTES");
		mostrarResumenCorrientes(cuentas);
	}
	
	private static CuentaBancaria crearCuenta() {
		
		//String iban = "ES01 0001 " + String.format("%02d %010d", rnd.nextInt(100), rnd.nextLong(10000000000L));
		String iban = faker.finance().iban("ES");
		switch(rnd.nextInt(3)) {
		case 0: // Cuenta ahorro
			return new CuentaAhorro(iban, faker.name().fullName(), rnd.nextDouble(100D), rnd.nextDouble(10.0));
		case 1: // Cuenta corriente
			return new CuentaCorriente(iban, faker.name().fullName(), rnd.nextDouble(100D), rnd.nextDouble(50));
		default: // Cuenta joven
			return new CuentaJoven(iban, faker.name().fullName(), rnd.nextDouble(100D), rnd.nextDouble(50), rnd.nextDouble(15));
		}
			
	}
	
	private static void mostrarCuentas(CuentaBancaria[] cuentas) {
		for (CuentaBancaria cb : cuentas) {
			System.out.println(cb);
			System.out.printf("Intereses generados: %.2f€\n", cb.calcularInteresAnual());
		}
	}
	
	private static void mostrarResumenCorrientes(CuentaBancaria[] cuentas) {
		System.out.println("-- Compatibles con CuentaCorriente (instanceof) --");
		for (CuentaBancaria cb : cuentas) {
			if (cb instanceof CuentaCorriente) {
				System.out.println(cb);
			}
		}

		System.out.println("\n-- Estrictamente CuentaCorriente (getClass) --");
		for (CuentaBancaria cb : cuentas) {
			if (cb != null && cb.getClass() == CuentaCorriente.class) {
				System.out.println(cb);
			}
		}
	}

}
