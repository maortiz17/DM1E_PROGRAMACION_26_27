package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio17.instrumentos;

public abstract class Viento extends Instrumento {

	private Material material;
	
	public Viento(String propietario, int dificultad, Material material) {
		super(propietario, dificultad);
		this.material = material;
	}

	
	public Material getMaterial() {
		return material;
	}
}
