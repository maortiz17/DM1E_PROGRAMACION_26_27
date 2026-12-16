package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio22.clases;

public class Pelicula {
	private static final String TITULO_DEFECTO = "Sin título";
	private static final int DURACION_DEFECTO = 90;
	private static final Categoria CATEGORIA_DEFECTO = Categoria.OTROS;

	private String titulo;
	private int duracion;
	private Categoria categoria;

	public Pelicula(String titulo, int duracion, Categoria categoria) {
		this.titulo = esTituloValido(titulo) ? titulo.trim() : TITULO_DEFECTO;
		this.duracion = (duracion > 0) ? duracion : DURACION_DEFECTO;
		this.categoria = (categoria != null) ? categoria : CATEGORIA_DEFECTO;
	}

	// Constructor de copia para permitir copias defensivas en Sala
	public Pelicula(Pelicula otra) {
		this(
			otra != null ? otra.titulo : TITULO_DEFECTO,
			otra != null ? otra.duracion : DURACION_DEFECTO,
			otra != null ? otra.categoria : CATEGORIA_DEFECTO
		);
	}

	public String getTitulo() {
		return titulo;
	}

	public boolean setTitulo(String titulo) {
		if (esTituloValido(titulo)) {
			this.titulo = titulo.trim();
			return true;
		}
		return false;
	}

	public int getDuracion() {
		return duracion;
	}

	public boolean setDuracion(int duracion) {
		if (duracion > 0) {
			this.duracion = duracion;
			return true;
		}
		return false;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public boolean setCategoria(Categoria categoria) {
		if (categoria != null) {
			this.categoria = categoria;
			return true;
		}
		return false;
	}

	private boolean esTituloValido(String texto) {
		return texto != null && !texto.trim().isEmpty();
	}

	@Override
	public String toString() {
		return String.format("%s (%d min - %s)", titulo, duracion, categoria);
	}
}