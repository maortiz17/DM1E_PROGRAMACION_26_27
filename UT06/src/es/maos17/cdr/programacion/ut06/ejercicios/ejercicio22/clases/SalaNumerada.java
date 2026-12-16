package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio22.clases;

public class SalaNumerada extends Sala {
	private static final int FILAS_DEFECTO = 5;
	private static final int BUTACAS_POR_FILA_DEFECTO = 5;

	// false = libre (valor por defecto en Java), true = ocupada
	private final boolean[][] butacas;

	public SalaNumerada(int numero, Pelicula pelicula, int filas, int butacasPorFila) {
		super(numero, pelicula);
		int filasValidas = (filas > 0) ? filas : FILAS_DEFECTO;
		int butacasValidas = (butacasPorFila > 0) ? butacasPorFila : BUTACAS_POR_FILA_DEFECTO;
		this.butacas = new boolean[filasValidas][butacasValidas];
	}

	public int getFilas() {
		return butacas.length;
	}

	public int getButacasPorFila() {
		return butacas[0].length;
	}

	// Copia defensiva de la matriz para que la vista pueda pintarla sin alterarla
	public boolean[][] getButacas() {
		boolean[][] copia = new boolean[butacas.length][butacas[0].length];
		for (int i = 0; i < butacas.length; i++) {
			for (int j = 0; j < butacas[i].length; j++) {
				copia[i][j] = butacas[i][j];
			}
		}
		return copia;
	}

	@Override
	public void limpiarSala() {
		for (int i = 0; i < butacas.length; i++) {
			for (int j = 0; j < butacas[i].length; j++) {
				butacas[i][j] = false;
			}
		}
	}

	@Override
	public int getEntradasDisponibles() {
		return getButacasDisponiblesDesde(1, 1);
	}

	public int getButacasDisponiblesDesde(int fila, int butaca) {
		if (!esPosicionValida(fila, butaca)) {
			return 0;
		}
		int disponibles = 0;
		int colInicio = butaca - 1;
		for (int i = fila - 1; i < butacas.length; i++) {
			for (int j = colInicio; j < butacas[i].length; j++) {
				if (!butacas[i][j]) {
					disponibles++;
				}
			}
			colInicio = 0;
		}
		return disponibles;
	}

	public int[][] venderEntradas(int fila, int butaca, int cantidad) {
		if (cantidad <= 0 || !esPosicionValida(fila, butaca)) {
			return null;
		}
		if (cantidad > getButacasDisponiblesDesde(fila, butaca)) {
			return null;
		}

		int[][] asignadas = new int[cantidad][2];
		int vendidas = 0;
		int colInicio = butaca - 1;

		for (int i = fila - 1; i < butacas.length && vendidas < cantidad; i++) {
			for (int j = colInicio; j < butacas[i].length && vendidas < cantidad; j++) {
				if (!butacas[i][j]) {
					butacas[i][j] = true;
					asignadas[vendidas][0] = i + 1;
					asignadas[vendidas][1] = j + 1;
					vendidas++;
				}
			}
			colInicio = 0;
		}
		return asignadas;
	}

	private boolean esPosicionValida(int fila, int butaca) {
		return fila >= 1 && fila <= butacas.length
				&& butaca >= 1 && butaca <= butacas[0].length;
	}

	@Override
	public String toString() {
		return super.toString() + String.format(" (Numerada - %dx%d)", getFilas(), getButacasPorFila());
	}
}