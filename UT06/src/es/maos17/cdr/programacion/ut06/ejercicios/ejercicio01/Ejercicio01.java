package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio01;

public class Ejercicio01 {

	public static void main(String[] args) {
		Fecha f1 = new Fecha(28, 12, 1999);

		for (int i = 0; i < 365; i++) {
			System.out.println(f1);
			f1.diaSiguiente();
		}

		System.out.println();
		// Fecha con año erróneo
		Fecha fMal = new Fecha(10, 10, 0);
		System.out.println(fMal);
		// Fecha con mes incorrecto
		fMal = new Fecha(10, 16, 2002);
		System.out.println(fMal);

		// Fecha con dia incorrecto
		fMal = new Fecha(32, 10, 2002);
		System.out.println(fMal);
		
		// Año no bisiesto
		fMal = new Fecha(29, 2, 2001);
		System.out.println(fMal);
		
		System.out.println();
		

		Fecha f = new Fecha(29, 2, 2004);
		System.out.println(f);
		f.diaSiguiente();
		System.out.println(f);

		f.setMes(4);
		f.setDia(20);
		System.out.println(f);
		f.diaSiguiente();
		System.out.println(f);
		f.setAnio(2023);
		f.setMes(12);
		f.setDia(31);
		System.out.println(f);
		f.diaSiguiente();
		System.out.println(f);

		Fecha f2 = new Fecha(10, 1, 2024);

		System.out.println(f.esMayorQue(f2)); // False
		System.out.println(f2.esMayorQue(f)); // True
	}

}
