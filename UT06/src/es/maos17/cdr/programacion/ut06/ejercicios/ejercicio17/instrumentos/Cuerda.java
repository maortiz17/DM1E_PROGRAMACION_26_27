package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio17.instrumentos;

public abstract class Cuerda extends Instrumento implements Afinable {
	
	private int numCuerdas;
	
	public Cuerda(String propietario, int dificultad, int numCuerdas) {
		super(propietario, dificultad);
		this.numCuerdas = numCuerdas;
	}
	
	public int getNumCuerdas() {
		return numCuerdas;
	}

}
