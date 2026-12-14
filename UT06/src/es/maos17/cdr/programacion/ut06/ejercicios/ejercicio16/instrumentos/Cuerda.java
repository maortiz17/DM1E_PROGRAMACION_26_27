package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio16.instrumentos;

public abstract class Cuerda extends Instrumento {
	
	private int numCuerdas;
	
	public Cuerda(String propietario, int dificultad, int numCuerdas) {
		super(propietario, dificultad);
		this.numCuerdas = numCuerdas;
	}
	
	public int getNumCuerdas() {
		return numCuerdas;
	}

}
