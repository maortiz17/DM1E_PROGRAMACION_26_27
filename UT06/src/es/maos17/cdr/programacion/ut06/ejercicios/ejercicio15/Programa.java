package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio15;
import java.util.Arrays;

/**
 * NOTA: ARCHIVOS .JAR, MAVEN Y pom.xml
 * -------------------------------------------------------------------------
 * 1. ¿Qué es un archivo .jar (Java ARchive)?
 *    En este caso, es una librería empaquetada (internamente un archivo
 *    comprimido .zip) que contiene las clases ya compiladas (.class) y los
 *    diccionarios de datos necesarios para poder importar y usar Datafaker
 *    en nuestro programa sin tener que escribir ese código desde cero.
 *
 * 2. ¿Qué es Maven?
 *    Es una herramienta que automatiza la gestión de proyectos Java y la
 *    descarga de librerías externas (dependencias), evitando tener que
 *    buscar, descargar y configurar archivos .jar manualmente.
 *
 * 3. ¿Qué es el archivo pom.xml (Project Object Model)?
 *    Es el archivo de configuración central del proyecto. En él definimos
 *    la versión de Java con la que compilamos y listamos las librerías
 *    externas que necesita nuestro programa para funcionar.
 *
 * 4. ¿Qué hemos hecho en este proyecto?
 *    - Convertimos el proyecto Java estándar a proyecto Maven para que
 *      Eclipse generase el archivo pom.xml en la carpeta raíz.
 *    - Declaramos la librería Datafaker dentro de <dependencies> usando
 *      sus tres coordenadas únicas: groupId (organización), artifactId
 *      (nombre de la librería) y version.
 *    - Al guardar pom.xml, Maven descargó automáticamente desde internet
 *      (repositorio Maven Central) tanto datafaker.jar como los .jar
 *      auxiliares que esta necesita para funcionar (dependencias
 *      transitivas), guardándolos en la caché local del equipo (~/.m2) y
 *      añadiéndolos al proyecto bajo "Maven Dependencies".
 *
 * 5. Ventaja principal:
 *    Si subimos el proyecto a GitHub o lo llevamos a otro ordenador con
 *    solo la carpeta src/ y el pom.xml, Maven reconstruirá y descargará
 *    todas las dependencias automáticamente sin repartir archivos .jar.
 */
import java.util.Locale;

import net.datafaker.Faker;
public class Programa {
	private static final int CANTIDAD = 20;

	public static void main(String[] args) {
		
		
		Faker faker = new Faker(Locale.of("es"));
		Persona[] personas = new Persona[CANTIDAD];
		
		for (int i = 0; i < personas.length; i++) {
			personas[i] = new Persona(faker.name().firstName(), faker.name().lastName());
		}
		System.out.println("Antes de ordenar");
		System.out.println(Arrays.toString(personas));
		
		Arrays.sort(personas);
		
		System.out.println("Después de ordenar");
		System.out.println(Arrays.toString(personas));
	}

}
