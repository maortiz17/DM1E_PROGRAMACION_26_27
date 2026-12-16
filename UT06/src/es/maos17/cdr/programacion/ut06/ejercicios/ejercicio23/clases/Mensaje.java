package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio23.clases;

public abstract class Mensaje {
	private int codigo;
	private String texto;

	public Mensaje(int codigo, String texto) {
		this.codigo = (codigo > 0) ? codigo : 1;
		this.texto = (texto != null) ? texto : "";
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		if (codigo > 0) {
			this.codigo = codigo;
		}
	}

	public String getTexto() {
		return texto;
	}

	protected void setTexto(String texto) {
		if (texto != null) {
			this.texto = texto;
		}
	}

	@Override
	public String toString() {
		return String.format("[%d] %s", codigo, texto);
	}
}