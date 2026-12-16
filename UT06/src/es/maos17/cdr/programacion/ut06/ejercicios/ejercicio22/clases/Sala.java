package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio22.clases;

public abstract class Sala {
	private final int numero;
	private Pelicula pelicula;

	public Sala(int numero, Pelicula pelicula) {
		this.numero = (numero > 0) ? numero : 1;
		this.pelicula = new Pelicula(pelicula);
	}

	public int getNumero() {
		return numero;
	}

	public Pelicula getPelicula() {
		return new Pelicula(this.pelicula);
	}

	public void setPelicula(Pelicula pelicula) {
		this.pelicula = new Pelicula(pelicula);
		limpiarSala();
	}

	public abstract int getEntradasDisponibles();

	public abstract void limpiarSala();

	@Override
	public String toString() {
		return String.format("Sala %d | Película: %s | Entradas disponibles: %d",
				numero, pelicula, getEntradasDisponibles());
	}
}