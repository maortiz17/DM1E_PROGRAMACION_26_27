package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio25.clases;

public abstract class Electrodomestico {
	private String marca;
	private int potenciaVatios;
	
	public Electrodomestico(String marca, int potenciaVatios) {
		this.marca = marca;
		this.potenciaVatios = potenciaVatios;
	}
	
	@Override
	public String toString() {
		return String.format("Marca: %s. Potencia %dw", marca, potenciaVatios);
	}
}
