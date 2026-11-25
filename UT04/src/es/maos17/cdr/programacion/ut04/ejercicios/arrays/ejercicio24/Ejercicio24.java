package es.maos17.cdr.programacion.ut04.ejercicios.arrays.ejercicio24;

public class Ejercicio24 {
    public static final int NUM_PLAZAS = 8;
    public static final int CAPACIDAD_RAMPA = 5;

    public static void main(String[] args) {
        String[] plazas = new String[NUM_PLAZAS];
        String[] rampa = new String[CAPACIDAD_RAMPA];

        // Pasos 1 a 8: Llenado de las 8 plazas
        registrarEntrada(plazas, rampa, "1111-AAA");
        registrarEntrada(plazas, rampa, "2222-BBB");
        registrarEntrada(plazas, rampa, "3333-CCC");
        registrarEntrada(plazas, rampa, "4444-DDD");
        registrarEntrada(plazas, rampa, "5555-EEE");
        registrarEntrada(plazas, rampa, "6666-FFF");
        registrarEntrada(plazas, rampa, "7777-GGG");
        registrarEntrada(plazas, rampa, "8888-HHH");

        // Paso 9: Intento de entrada de matrícula ya aparcada
        registrarEntrada(plazas, rampa, "3333-CCC");

        // Pasos 10 a 14: Llenado de los 5 puestos de la rampa
        registrarEntrada(plazas, rampa, "9001-RMP");
        registrarEntrada(plazas, rampa, "9002-RMP");
        registrarEntrada(plazas, rampa, "9003-RMP");
        registrarEntrada(plazas, rampa, "9004-RMP");
        registrarEntrada(plazas, rampa, "9005-RMP");

        // Paso 15: Intento de entrada de matrícula ya en la rampa
        registrarEntrada(plazas, rampa, "9002-RMP");

        // Paso 16: Recinto completo (parking y rampa llenos)
        registrarEntrada(plazas, rampa, "9999-ZZZ");

        // Paso 17: Sale Plaza 4 -> entra 9001-RMP y avanza la rampa
        registrarSalida(plazas, rampa, "4444-DDD");

        // Paso 18: Salida de vehículo inexistente
        registrarSalida(plazas, rampa, "0000-XXX");

        // Paso 19: Salida de vehículo que está esperando en la rampa
        registrarSalida(plazas, rampa, "9003-RMP");

        // Paso 20: Sale Plaza 1 -> entra 9002-RMP y avanza la rampa
        registrarSalida(plazas, rampa, "1111-AAA");
    }

    public static void registrarEntrada(String[] plazas, String[] rampa, String matricula) {
        if (matricula == null || matricula.trim().isEmpty()) {
            System.out.println("Error: Matrícula no válida.");
            return;
        }
        String mat = matricula.trim().toUpperCase();

        if (buscarMatricula(plazas, mat) != -1) {
            System.out.println("Error [" + mat + "]: El vehículo ya está aparcado.");
            return;
        }
        if (buscarMatricula(rampa, mat) != -1) {
            System.out.println("Error [" + mat + "]: El vehículo ya está esperando en la rampa.");
            return;
        }

        int plazaLibre = buscarPrimerHueco(plazas);
        if (plazaLibre != -1) {
            plazas[plazaLibre] = mat;
            System.out.println("Entrada [" + mat + "]: Ocupa la Plaza " + (plazaLibre + 1) + ".");
            mostrarEstado(plazas, rampa);
            return;
        }

        int puestoRampa = buscarPrimerHueco(rampa);
        if (puestoRampa != -1) {
            rampa[puestoRampa] = mat;
            System.out.println("Entrada [" + mat + "]: Parking lleno -> Pasa a Rampa [" + (puestoRampa + 1) + "º].");
            mostrarEstado(plazas, rampa);
        } else {
            System.out.println("Error [" + mat + "]: Acceso denegado (parking y rampa completos).");
        }
    }

    public static void registrarSalida(String[] plazas, String[] rampa, String matricula) {
        if (matricula == null || matricula.trim().isEmpty()) {
            System.out.println("Error: Matrícula no válida.");
            return;
        }
        String mat = matricula.trim().toUpperCase();

        int idxPlaza = buscarMatricula(plazas, mat);
        if (idxPlaza == -1) {
            if (buscarMatricula(rampa, mat) != -1) {
                System.out.println("Error [" + mat + "]: Está en la rampa, no aparcado en el interior.");
            } else {
                System.out.println("Error [" + mat + "]: El vehículo no se encuentra en el aparcamiento.");
            }
            return;
        }

        plazas[idxPlaza] = null;
        if (rampa[0] != null) {
            String siguienteCoche = avanzarRampa(rampa);
            plazas[idxPlaza] = siguienteCoche;
            System.out.println("Salida [" + mat + "] de Plaza " + (idxPlaza + 1)
                    + " -> Entra [" + siguienteCoche + "] desde la rampa a la Plaza " + (idxPlaza + 1) + ".");
        } else {
            System.out.println("Salida [" + mat + "]: Queda libre la Plaza " + (idxPlaza + 1) + ".");
        }
        mostrarEstado(plazas, rampa);
    }

    private static String avanzarRampa(String[] rampa) {
        String primero = rampa[0];
        for (int i = 0; i < rampa.length - 1; i++) {
            rampa[i] = rampa[i + 1];
        }
        rampa[rampa.length - 1] = null;
        return primero;
    }

    private static int buscarMatricula(String[] array, String matricula) {
        for (int i = 0; i < array.length; i++) {
            if (matricula.equals(array[i])) {
                return i;
            }
        }
        return -1;
    }

    private static int buscarPrimerHueco(String[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == null) {
                return i;
            }
        }
        return -1;
    }

    public static void mostrarEstado(String[] plazas, String[] rampa) {
        System.out.print("   Plazas: ");
        for (int i = 0; i < plazas.length; i++) {
            System.out.print("[" + (i + 1) + ":" + (plazas[i] != null ? plazas[i] : "LIBRE") + "] ");
        }

        int enEspera = 0;
        for (String coche : rampa) {
            if (coche != null) {
                enEspera++;
            }
        }

        System.out.print("\n   Rampa (" + enEspera + "/" + rampa.length + "): ");
        if (enEspera == 0) {
            System.out.print("Vacía");
        } else {
            for (int i = 0; i < enEspera; i++) {
                System.out.print((i + 1) + "º[" + rampa[i] + "] ");
            }
        }
        System.out.println("\n");
    }
}
