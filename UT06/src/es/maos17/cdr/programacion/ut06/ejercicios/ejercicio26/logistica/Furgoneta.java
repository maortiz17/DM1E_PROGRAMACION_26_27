package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio26.logistica;

public class Furgoneta extends Vehiculo {
	public Furgoneta(String matricula, String marca, int capacidadMaxKg, Motor motor, Conductor conductor, String coordenadasGPS) {
		super(matricula, marca, capacidadMaxKg, motor, conductor, coordenadasGPS);
	}

	public Furgoneta(String matricula, String marca, int capacidadMaxKg, Motor motor, String coordenadasGPS) {
		this(matricula, marca, capacidadMaxKg, motor, null, coordenadasGPS);
	}
}
