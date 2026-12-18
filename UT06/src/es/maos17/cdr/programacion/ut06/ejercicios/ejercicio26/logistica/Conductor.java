package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio26.logistica;

public class Conductor {
	private final String nombre;
	private final String licencia;
	
	public Conductor(String nombre, String licencia) {
		this.nombre = nombre;
		this.licencia = licencia;
	}

	public String getNombre() {
		return nombre;
	}

	public String getLicencia() {
		return licencia;
	}
	
	@Override
	public String toString() {
		return String.format("%s (licencia %s)", nombre, licencia);
	}
}
