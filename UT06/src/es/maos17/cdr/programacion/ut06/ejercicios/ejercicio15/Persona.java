package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio15;

public class Persona implements Comparable<Persona>  {
	private String nombre;
	private String apellidos;
	
	public Persona(String nombre, String apellidos){
		this.nombre = nombre;
		this.apellidos = apellidos;
	}
	
	@Override
	public String toString() {
		return String.format("%s %s", nombre, apellidos);
	}
	
	@Override
	public int compareTo(Persona otro) {
	    if (otro == null) {
	        return 1;
	    }
	    int cmpApellidos = this.apellidos.compareToIgnoreCase(otro.apellidos);
	    if (cmpApellidos != 0) {
	        return cmpApellidos;
	    }
	    return this.nombre.compareToIgnoreCase(otro.nombre);
	}
	
}
