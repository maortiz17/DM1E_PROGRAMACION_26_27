package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio01;

/*
 * En caso de errores en la fecha, lo correcto sería lanzar excepciones.
 * Como no lo hemos estudiado utilizaremos flags y valores por defecto, pero
 * no es lo más adecuado
 */
public class Fecha {
	private static final int DIA_DEFECTO = 1;
	private static final int MES_DEFECTO = 1;
	private static final int ANIO_DEFECTO = 1970;
	
	private int dia;
	private int mes;
	private int anio;
	
	public Fecha() {
		this(DIA_DEFECTO, MES_DEFECTO, ANIO_DEFECTO);
	}
	
	public Fecha (int dia, int mes, int anio) {
		if (anio != 0 && mes >= 1 && mes <= 12 && dia >= 1 && dia <= getUltimoDia(mes, anio)) {
			this.dia = dia;
			this.mes = mes;
			this.anio = anio;
		} else {
			this.dia = DIA_DEFECTO;
			this.mes= MES_DEFECTO;
			this.anio = ANIO_DEFECTO;
		}
	}

	public int getDia() {
		return dia;
	}

	public boolean setDia(int dia) {
		if (dia >= 1 && dia <= getUltimoDia(this.mes, this.anio)) {
			this.dia = dia;
			return true;
		}
		return false;
	}
	
	private boolean esBisiesto(int anio) {
		// Todos los años bisiestos son divisibles entre 4. 
		// Aquellos años que son divisibles entre 4, pero no entre 100, son bisiestos. 
		// Los años que son divisibles entre 100, pero no entre 400, no son bisiestos.
		return ((anio % 4 == 0) && ((anio % 100 != 0 || anio % 400 == 0)));
	}

	public int getMes() {
		return mes;
	}

	public boolean setMes(int mes) {
		if (mes >= 1 && mes <= 12 && this.dia <= getUltimoDia(mes, this.anio)) {
			this.mes = mes;
			return true;
		}
		return false;
	}
	
	private int getUltimoDia(int mes, int anio) {
		return switch (mes) {
			case 1, 3, 5, 7, 8, 10, 12 -> 31;
			case 4, 6, 9, 11 -> 30;
			default -> esBisiesto(anio) ? 29 : 28;
		};
	}

	public int getAnio() {
		return anio;
	}

	public boolean setAnio(int anio) {
		if (anio != 0) {
			if (this.dia <= getUltimoDia(this.mes, anio)) {
				this.anio = anio;
				return true;
			}
		}
		return false;
	}
	
	public void diaSiguiente() {
		this.dia++;
		if (this.dia > getUltimoDia(this.mes, this.anio)) {
			this.dia = 1;
			this.mes++;
			if (this.mes > 12) {
				this.mes = 1;
				this.anio++;
				if (this.anio == 0) {
					this.anio = 1;
				}
			}
		}
	}
	
	public boolean esMayorQue(Fecha f) {
		if (f == null) {
			return true;
		}
		if (this.anio > f.getAnio()) {
			return true;
		} else if (this.anio == f.getAnio()) {
			if (this.mes > f.getMes()) {
				return true;
			} else if (this.mes == f.getMes()) {
				if (this.dia > f.getDia()) {
					return true;
				}
			}
		}
		return false;
	}
	
	@Override
	public String toString() {
		return String.format("%02d-%02d-%04d", dia, mes, anio);
	}
}
