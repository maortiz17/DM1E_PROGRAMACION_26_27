package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio26.logistica;

public class Motor {
	private final TipoCombustible tipoCombustible;
	private final int potenciaCV;
	
	public Motor(TipoCombustible tipoCombustible, int potenciaCV) {
		this.tipoCombustible = tipoCombustible;
		this.potenciaCV = potenciaCV;
	}

	public TipoCombustible getTipoCombustible() {
		return tipoCombustible;
	}

	public int getPotenciaCV() {
		return potenciaCV;
	}
	
	@Override
	public String toString() {
		return String.format("%s (%d CV)", tipoCombustible, potenciaCV);
	}
}
