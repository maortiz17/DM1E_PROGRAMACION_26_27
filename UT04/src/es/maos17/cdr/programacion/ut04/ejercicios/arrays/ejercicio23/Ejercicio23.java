package es.maos17.cdr.programacion.ut04.ejercicios.arrays.ejercicio23;

public class Ejercicio23 {
    private static final String[] NOMBRES_DIAS = {
        "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"
    };

    public static void main(String[] args) {
        // Carga inicial según la tabla de pruebas
        RegistroDia[] semana = {
            new RegistroDia(10500, 7.8),
            new RegistroDia(12200, 9.1),
            new RegistroDia(6400, 4.7),
            new RegistroDia(11000, 8.2),
            new RegistroDia(14800, 11.0),
            new RegistroDia(10100, 7.5),
            new RegistroDia(8000, 5.9)
        };

        mostrarInforme(semana);

        // Prueba de actualización manual posterior
        System.out.println("\n--- Tras sincronizar datos nuevos del domingo ---");
        actualizarDia(semana, "Domingo", 13500, 10.1);
        mostrarInforme(semana);
    }

    public static boolean actualizarDia(RegistroDia[] semana, String nombreDia, int pasos, double distanciaKm) {
        int indice = buscarIndiceDia(nombreDia);
        if (indice == -1) {
            return false;
        }
        semana[indice].actualizar(pasos, distanciaKm);
        return true;
    }

    private static int buscarIndiceDia(String nombreDia) {
        if (nombreDia == null) {
            return -1;
        }
        for (int i = 0; i < NOMBRES_DIAS.length; i++) {
            if (NOMBRES_DIAS[i].equalsIgnoreCase(nombreDia.trim())) {
                return i;
            }
        }
        return -1;
    }

    public static int calcularTotalPasos(RegistroDia[] semana) {
        int total = 0;
        for (RegistroDia dia : semana) {
            total += dia.getPasos();
        }
        return total;
    }

    public static double calcularTotalDistancia(RegistroDia[] semana) {
        double total = 0.0;
        for (RegistroDia dia : semana) {
            total += dia.getDistanciaKm();
        }
        return total;
    }

    public static int obtenerIndiceMasActivo(RegistroDia[] semana) {
        int idxMax = 0;
        for (int i = 1; i < semana.length; i++) {
            if (semana[i].getPasos() > semana[idxMax].getPasos()) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static int obtenerIndiceMenosActivo(RegistroDia[] semana) {
        int idxMin = 0;
        for (int i = 1; i < semana.length; i++) {
            if (semana[i].getPasos() < semana[idxMin].getPasos()) {
                idxMin = i;
            }
        }
        return idxMin;
    }

    public static int contarDiasObjetivo(RegistroDia[] semana) {
        int cumplidos = 0;
        for (RegistroDia dia : semana) {
            if (dia.isObjetivoCumplido()) {
                cumplidos++;
            }
        }
        return cumplidos;
    }

    public static int calcularMejorRacha(RegistroDia[] semana) {
        int mejorRacha = 0;
        int rachaActual = 0;
        for (RegistroDia dia : semana) {
            if (dia.isObjetivoCumplido()) {
                rachaActual++;
                if (rachaActual > mejorRacha) {
                    mejorRacha = rachaActual;
                }
            } else {
                rachaActual = 0;
            }
        }
        return mejorRacha;
    }

    public static double calcularMediaLaborables(RegistroDia[] semana) {
        int suma = 0;
        for (int i = 0; i < 5; i++) { // Lunes (0) a Viernes (4)
            suma += semana[i].getPasos();
        }
        return suma / 5.0;
    }

    public static double calcularMediaFinDeSemana(RegistroDia[] semana) {
        int suma = semana[5].getPasos() + semana[6].getPasos(); // Sábado (5) y Domingo (6)
        return suma / 2.0;
    }

    public static void mostrarInforme(RegistroDia[] semana) {
        int totalPasos = calcularTotalPasos(semana);
        double totalKm = calcularTotalDistancia(semana);
        int idxMax = obtenerIndiceMasActivo(semana);
        int idxMin = obtenerIndiceMenosActivo(semana);
        double mediaLab = calcularMediaLaborables(semana);
        double mediaFinde = calcularMediaFinDeSemana(semana);

        System.out.println("=== INFORME SEMANAL DE ACTIVIDAD ===");
        System.out.printf("1. Resumen global: %,d pasos (media: %.2f) | %.2f km (media: %.2f km)%n",
                totalPasos, totalPasos / (double) semana.length,
                totalKm, totalKm / semana.length);

        System.out.printf("2. Más activo: %s (%,d pasos, %.1f km, objetivo: %s)%n",
                NOMBRES_DIAS[idxMax], semana[idxMax].getPasos(), semana[idxMax].getDistanciaKm(),
                semana[idxMax].isObjetivoCumplido() ? "Sí" : "No");
        System.out.printf("   Menos activo: %s (%,d pasos, %.1f km, objetivo: %s)%n",
                NOMBRES_DIAS[idxMin], semana[idxMin].getPasos(), semana[idxMin].getDistanciaKm(),
                semana[idxMin].isObjetivoCumplido() ? "Sí" : "No");

        System.out.printf("3. Cumplimiento: %d/%d días | Mejor racha: %d días consecutivos%n",
                contarDiasObjetivo(semana), semana.length, calcularMejorRacha(semana));

        String tramoMasActivo = (mediaLab > mediaFinde) ? "días laborables"
                : (mediaFinde > mediaLab) ? "fin de semana" : "ambos tramos por igual";
        System.out.printf("4. Medias: Laborables = %.2f pasos | Fin de semana = %.2f pasos -> Más activo en %s%n",
                mediaLab, mediaFinde, tramoMasActivo);
    }
}
