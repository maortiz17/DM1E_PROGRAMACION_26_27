package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio02;

import java.time.LocalDate;

import es.maos17.cdr.programacion.ut06.ejercicios.ejercicio01.Fecha;

public class Persona {
	private static final int MAYOR_EDAD = 18;
	
	private String nombre;
	private String direccion;
	private String codPostal;
	private String ciudad;
	private Fecha fNacimiento;
	
	public Persona(String nombre, String direccion, String codPostal, String ciudad, Fecha fNacimiento) {
		this.nombre = nombre;
		this.direccion = direccion;
		this.codPostal = codPostal;
		this.ciudad = ciudad;
		this.fNacimiento = fNacimiento;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getCodPostal() {
		return codPostal;
	}

	public void setCodPostal(String codPostal) {
		this.codPostal = codPostal;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public Fecha getfNacimiento() {
		return fNacimiento;
	}

	public void setfNacimiento(Fecha fNacimiento) {
		this.fNacimiento = fNacimiento;
	}
	
	public boolean esMayorDeEdad() {
	    LocalDate hoy = LocalDate.now();
	    int anios = hoy.getYear() - fNacimiento.getAnio();

	    if (anios > MAYOR_EDAD) {
	        return true;
	    }
	    if (anios == MAYOR_EDAD && hoy.getMonthValue() > fNacimiento.getMes()) {
	        return true;
	    }
	    return anios == MAYOR_EDAD
	            && hoy.getMonthValue() == fNacimiento.getMes()
	            && hoy.getDayOfMonth() >= fNacimiento.getDia();
	}

	public boolean esMayorEdadB() {
	    LocalDate fMayorEdad = LocalDate.of(
	            fNacimiento.getAnio(), fNacimiento.getMes(), fNacimiento.getDia())
	            .plusYears(MAYOR_EDAD);
	    return !fMayorEdad.isAfter(LocalDate.now());
	}
	
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Nombre: ");
		builder.append(nombre);
		builder.append("\nFecha de nacimiento: ");
		builder.append(fNacimiento);
		builder.append("\nDirección: ");
		builder.append(direccion);
		builder.append("\n");
		builder.append(codPostal);
		builder.append(" ");
		builder.append(ciudad);
		return builder.toString();
	}
}
