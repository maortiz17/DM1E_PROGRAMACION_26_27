package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio23.clases;

public class MensajeEncriptado extends Mensaje implements IEncriptable {

	public MensajeEncriptado(int codigo, String textoOriginal, int codigoSecreto) {
		super(codigo, textoOriginal);
		setTexto(encriptar(getTexto(), codigoSecreto));
	}

	@Override
	public String encriptar(String texto, int codigoSecreto) {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < texto.length(); i++) {
			char c = (char) (texto.charAt(i) + codigoSecreto + i);
			sb.append(c);
		}
		return sb.toString();
	}

	@Override
	public String desencriptar(int codigoSecreto) {
		String cifrado = getTexto();
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < cifrado.length(); i++) {
			char c = (char) (cifrado.charAt(i) - codigoSecreto - i);
			sb.append(c);
		}
		return sb.toString();
	}
}