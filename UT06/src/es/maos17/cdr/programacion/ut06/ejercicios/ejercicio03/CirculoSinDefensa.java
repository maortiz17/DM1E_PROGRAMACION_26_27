package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio03;

public class CirculoSinDefensa {
	private static final int RADIO_DEFECTO = 1;
	// Atributos
	private final String nombre;
	private final Punto centro;
	private final int radio;
	
	// Constructores
	public CirculoSinDefensa(Punto centro, int radio, String nombre) {
		if (radio <= 0) {
			radio = RADIO_DEFECTO; // Lanzar excepción más adelante
		}
		this.centro = centro;
		this.radio = radio;
		this.nombre = nombre;
	}
	
	public CirculoSinDefensa(int x, int y, int radio, String nombre) {
		this(new Punto(x, y), radio, nombre);
	}

	public String getNombre() {
		return nombre;
	}

	// Hacemos los círculos inmutables (no hay métodos setter)
	public Punto getCentro() {
		return centro;
	}

	public int getRadio() {
		return radio;
	}

	@Override
	public String toString() {
		return "Circulo " + nombre + " [centro=(" + centro.getX() + ", " + centro.getY() + "), radio=" + radio + "]";
	}
	
	
}
