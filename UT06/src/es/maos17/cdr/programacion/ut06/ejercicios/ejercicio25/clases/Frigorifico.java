package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio25.clases;

public class Frigorifico extends Electrodomestico implements ConectableWifi {
	private int temperatura;
	private String redWifi;
	
	public Frigorifico(String marca, int potenciaVatios, int temperatura) {
		super(marca, potenciaVatios);
		this.temperatura =temperatura;
	}
	
	@Override
	public boolean conectarWifi(String redWifi) {
		if (redWifi != null && !redWifi.trim().isEmpty()) {
			this.redWifi = redWifi;
			return true;
		}
		return false;
	}
	
	@Override
	public void desconectarWifi() {
		this.redWifi = null;
	}
	
	@Override
	public boolean estaConectado() {
		return redWifi != null;
	}
	
	@Override
	public String toString() {
		return String.format("Frigorífico: %s. Temperatura: %d ºC", super.toString(), temperatura);	}
}
