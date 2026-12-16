package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio22.clases;

public class SalaNoNumerada extends Sala {
	private static final int AFORO_DEFECTO = 50;

	private final int aforoTotal;
	private int entradasVendidas;

	public SalaNoNumerada(int numero, Pelicula pelicula, int aforoTotal) {
		super(numero, pelicula);
		this.aforoTotal = (aforoTotal > 0) ? aforoTotal : AFORO_DEFECTO;
		this.entradasVendidas = 0;
	}

	public int getAforoTotal() {
		return aforoTotal;
	}

	@Override
	public int getEntradasDisponibles() {
		return aforoTotal - entradasVendidas;
	}

	@Override
	public void limpiarSala() {
		this.entradasVendidas = 0;
	}

	public boolean venderEntradas(int cantidad) {
		if (cantidad <= 0 || cantidad > getEntradasDisponibles()) {
			return false;
		}
		this.entradasVendidas += cantidad;
		return true;
	}

	@Override
	public String toString() {
		return super.toString() + String.format(" (No numerada - Aforo: %d)", aforoTotal);
	}
}