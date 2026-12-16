package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio22.clases;

public enum Categoria {
	ACCION("Acción"),
	DRAMA("Drama"),
	COMEDIA("Comedia"),
	INTRIGA("Intriga"),
	FAMILIAR("Familiar"),
	BELICA("Bélica"),
	OTROS("Otros");

	private final String nombreFormateado;

	private Categoria(String nombreFormateado) {
		this.nombreFormateado = nombreFormateado;
	}

	@Override
	public String toString() {
		return nombreFormateado;
	}
}