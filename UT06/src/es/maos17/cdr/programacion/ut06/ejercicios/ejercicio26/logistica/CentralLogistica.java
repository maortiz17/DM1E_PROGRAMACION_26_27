package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio26.logistica;

/*
 * Cuestión 1: Un vehículo "tiene un motor", no "es un motor". La relación es de asociación, no de herencia.
 * Será una agregación y no una composición porque el ciclo de vida de ambos objetos (Vehiculo-Motor) es independiente.
 * El motor puede seguir existiendo fuera del vehículo, y pasar a ser un miembro de un objeto diferente.
 * Al entrar al taller se permite "trasplantar" el motor a otro vehículo. Además, 
 * la herencia es estática (no permite cambiar de clase en tiempo de ejecución), 
 * mientras que la agregación sí permite reemplazar el Motor mediante setMotor.
 * 
 * Cuestión 2: Tanto Vehiculo-Motor (1..1) como Vehiculo-Conductor (0..1) son agregaciones,
 * pero su distinta multiplicidad se refleja en el diseño de la clase: Motor figura en todos
 * los constructores, mientras que existen constructores sobrecargados que omiten Conductor y
 * delegan pasando null. Del mismo modo, setConductor acepta null para poder dejar el vehículo
 * sin conductor asignado, mientras que setMotor y la validación asociada impiden que el vehículo
 * se quede sin motor (en esta solución, asignando un motor por defecto al no usar excepciones).
 * 
 * Cuestión 3: La capacidad de refrigeración y localización se modelan como interfaces (reflejan comportamientos) porque 
 * pueden implementarse en objetos de otras clases, como en el caso de los contenedores, controlando que los métodos fijados 
 * en la interfaz se implementen en dichas clases. Esto permite crear métodos como los de la clase CentralLogistica, que 
 * permiten tratar objetos de diferentes clases sin relación aparente pero con comportamientos similares (por haber 
 * implementado las mismas interfaces).
 */
public class CentralLogistica {
	private static final double TEMPERATURA_OBJETIVO = 4.0;
	
	public static void main(String[] args) {
		Motor diesel = new Motor(TipoCombustible.DIESEL, 420);
		Motor electrico = new Motor(TipoCombustible.ELECTRICO, 150);
		Motor hibrido = new Motor(TipoCombustible.HIBRIDO, 190);
		Motor repuesto = new Motor(TipoCombustible.ELECTRICO, 500);

		Conductor ana = new Conductor("Ana López", "C+E");
		Conductor carlos = new Conductor("Carlos Ruiz", "B");

		Camion camion = new Camion("1234 BCD", "Volvo", 12000, diesel, ana, "40.4168, -3.7038");
		Furgoneta furgoneta = new Furgoneta("5678 FGH", "Ford", 1500, electrico, "40.4530, -3.6883");
		FurgonetaIsoterma isoterma = new FurgonetaIsoterma("9012 JKL", "Mercedes", 1800, hibrido, carlos,
				"40.4721, -3.6602", 12.5);
		Furgoneta furgonetaMotorDefecto = new Furgoneta("3456 MNP", "Renault", 1200, null, "40.4000, -3.7000");
		ContenedorRefrigerado contenedor = new ContenedorRefrigerado(18.0, "41.3851, 2.1734");

		System.out.println("=== ESTADO INICIAL ===");
		Vehiculo[] flota = { camion, furgoneta, isoterma, furgonetaMotorDefecto };
		for (Vehiculo v : flota) {
			System.out.println(v);
		}
		System.out.println(contenedor);

		// 1. Ajuste de temperatura a 4.0 ºC en elementos climatizables
		System.out.println("\n=== AJUSTE DE TEMPERATURA ===");
		Climatizable[] climatizables = { isoterma, contenedor };
		ajustarTemperatura(climatizables);
		for (Climatizable c : climatizables) {
			System.out.println(c);
		}

		// 2. Actualización y consulta de localización GPS
		System.out.println("\n=== LOCALIZACIÓN GPS ===");
		camion.setCoordenadas("40.4200, -3.6900");
		contenedor.setCoordenadas("39.4699, -0.3763");
		Localizable[] localizables = { camion, furgoneta, isoterma, furgonetaMotorDefecto, contenedor };
		imprimirLocalizacion(localizables);

		// 3. Cambio de motor y de conductor en tiempo de ejecución
		System.out.println("\n=== TRAS TALLER Y REASIGNACIÓN ===");
		camion.setMotor(repuesto);
		camion.setConductor(null);
		furgoneta.setConductor(ana);
		System.out.println(camion);
		System.out.println(furgoneta);
	}

	private static void ajustarTemperatura(Climatizable[] climatizables) {
		for (int i = 0; i < climatizables.length; i++) {
			if (climatizables[i] != null) {
				climatizables[i].establecerTemperatura(TEMPERATURA_OBJETIVO);
			}
		}
	}

	private static void imprimirLocalizacion(Localizable[] localizables) {
		for (Localizable loc : localizables) {
			if (loc != null) {
				System.out.println(loc.obtenerCoordenadas());
			}
		}
	}
}
