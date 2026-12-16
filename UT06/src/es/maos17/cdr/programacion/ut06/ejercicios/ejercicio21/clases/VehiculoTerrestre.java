package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio21.clases;

public abstract class VehiculoTerrestre extends Vehiculo {
	private int numRuedas;

	public VehiculoTerrestre(String nombrePropietario, int numRuedas) {
		super(nombrePropietario);
		this.numRuedas = numRuedas;
	}
	
	public int getNumRuedas() {
		return numRuedas;
	}

}
