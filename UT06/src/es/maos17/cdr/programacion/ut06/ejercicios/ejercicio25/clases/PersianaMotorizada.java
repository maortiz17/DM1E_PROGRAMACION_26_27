package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio25.clases;

public class PersianaMotorizada implements Programable{
	private String habitacion;
	private int porcentajeApertura;
	private int horaProgramada;
	
	public PersianaMotorizada(String habitacion, int porcentajeApertura) {
		this.habitacion = habitacion;
		if (porcentajeApertura >= 0 && porcentajeApertura <= 100) {
			this.porcentajeApertura = porcentajeApertura;
		}
		this.horaProgramada = -1;
	}
	
	@Override
	public boolean programarEncendido(int hora) {
		if (hora >= -1 && hora <= 23) {
			horaProgramada = hora; // Considero que -1 elimina la programación
			return true;
		}
		return false;
	}
	
	@Override
	public String obtenerProgramacion() {
		if (horaProgramada != -1) {
			return String.format("Programado a las %02d:00", horaProgramada);
		} else {
			return "Sin programación activa";
		}
	}
	
	@Override
	public String toString() {
		return String.format("Persiana motorizada: Habitación: %s. Apertura: %3d %%", habitacion, porcentajeApertura);	}
}
