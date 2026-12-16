package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio19.clases;

public class Elipse extends Conica {
	public Elipse(double semiejeMayor, double semiejeMenor) {
		super(semiejeMayor, semiejeMenor);
	}

	@Override
	public double perimetro() {
		return 2 * Math.PI * Math.sqrt((Math.pow(getSemiejeMayor(), 2) + Math.pow(getSemiejeMenor(), 2)) / 2);
	}

}
