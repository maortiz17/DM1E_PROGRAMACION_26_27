package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio25.clases;

public class BombillaInteligente extends Luminaria implements ConectableWifi, Programable{
	private int intensidad;
	private String redWifi;
	private int horaProgramada;
	
	public BombillaInteligente(String ubicacion, boolean encendida, int intensidad) {
		super(ubicacion, encendida);
		if (intensidad >= 0 && intensidad <= 100) {
			this.intensidad = intensidad;
		}
		this.horaProgramada = -1;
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
		return String.format("Bombilla inteligente: %s. Intensidad: %3d %%", super.toString(), intensidad);	}
}
