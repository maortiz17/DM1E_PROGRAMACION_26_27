package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio26.logistica;

public class ContenedorRefrigerado implements Climatizable, Localizable {
	private double temperaturaActual;
	private String coordenadasGPS;

	public ContenedorRefrigerado(double temperaturaActual, String coordenadasGPS) {
		this.temperaturaActual = temperaturaActual;
		this.coordenadasGPS = coordenadasGPS;
	}
	
	@Override
	public double getTemperaturaActual() {
		return temperaturaActual;
	}
	
	@Override
	public void establecerTemperatura(double temperaturaActual) {
		this.temperaturaActual = temperaturaActual;
	}
	
	@Override
	public String obtenerCoordenadas() {
		return coordenadasGPS;
	}
	
	public void setCoordenadas(String coordenadasGPS) {
		if (coordenadasGPS != null && !coordenadasGPS.isBlank()) {
			this.coordenadasGPS = coordenadasGPS;
		}
	}

	@Override
	public String toString() {
		return String.format("ContenedorRefrigerado | Temp.: %.1f ºC | GPS: %s",
				temperaturaActual, coordenadasGPS);
	}
}
