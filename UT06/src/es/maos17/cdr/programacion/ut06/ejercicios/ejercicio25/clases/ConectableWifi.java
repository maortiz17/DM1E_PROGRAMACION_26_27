package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio25.clases;

public interface ConectableWifi {
	boolean conectarWifi(String red);
	
	void desconectarWifi();
	
	boolean estaConectado();
}
