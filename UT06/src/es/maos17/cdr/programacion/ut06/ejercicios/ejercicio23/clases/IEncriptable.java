package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio23.clases;

public interface IEncriptable {
	String encriptar(String texto, int codigoSecreto);

	String desencriptar(int codigoSecreto);
}
