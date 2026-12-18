package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio26.logistica;

public class FurgonetaIsoterma extends Furgoneta implements Climatizable{
	private double temperaturaActual;
	
	public FurgonetaIsoterma(String matricula, String marca, int capacidadMaxKg, Motor motor, Conductor conductor, String coordenadasGPS, double temperaturaActual) {
		super(matricula, marca, capacidadMaxKg, motor, conductor, coordenadasGPS);
		this.temperaturaActual = temperaturaActual;
	}

	public FurgonetaIsoterma(String matricula, String marca, int capacidadMaxKg, Motor motor, String coordenadasGPS, double temperaturaActual) {
		this(matricula, marca, capacidadMaxKg, motor, null, coordenadasGPS, temperaturaActual);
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
	public String toString() {
		return String.format("%s | Temp.: %.1f ºC", super.toString(), temperaturaActual);
	}
}
