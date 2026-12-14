package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio16.instrumentos;

public abstract class Instrumento {
	private String propietario;
	private int dificultad;
	
	public Instrumento(String propietario, int dificultad) {
		this.propietario = propietario;
		this.dificultad = dificultad;
	}
	
	public String getPropietario() {
		return propietario;
	}
	
	public int getDificultad() {
		return dificultad;
	}
	
	public abstract void tocar();
	
	public abstract void parar();
	
	public boolean esMasDificil(Instrumento instrumento) {
		if (instrumento == null) {
			return true;
		}
		return dificultad > instrumento.getDificultad();
	}
}
