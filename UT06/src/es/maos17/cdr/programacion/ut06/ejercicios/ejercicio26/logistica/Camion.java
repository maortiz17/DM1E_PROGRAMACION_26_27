package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio26.logistica;

public class Camion extends Vehiculo {
	
	public Camion(String matricula, String marca, int capacidadMaxKg, Motor motor, Conductor conductor, String coordenadasGPS) {
		super(matricula, marca, capacidadMaxKg, motor, conductor, coordenadasGPS);
	}

	public Camion(String matricula, String marca, int capacidadMaxKg, Motor motor, String coordenadasGPS) {
		this(matricula, marca, capacidadMaxKg, motor, null, coordenadasGPS);
	}
}
