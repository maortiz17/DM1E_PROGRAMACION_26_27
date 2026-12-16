package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio25.clases;

public abstract class Luminaria {
	private String ubicacion;
	private boolean encendida;
	
	public Luminaria(String ubicacion, boolean encendida) {
		this.ubicacion = ubicacion;
		this.encendida = encendida;
	}
	
	@Override
	public String toString() {
		return String.format("Ubicación: %s. Estado: %s", ubicacion, encendida ? "Encendida" : "Apagada");
	}
}
