package es.maos17.cdr.programacion.ut04.ejercicios.arrays2d.ejercicio07; // Ajusta al paquete que uses

import java.util.Random;

public class Juego {
    public static void main(String[] args) {
        Random r = new Random();

        Jugador humano = new Jugador("Jugador");
        Jugador cpu = new Jugador("CPU");

        while (humano.tieneBarcosVivos() && cpu.tieneBarcosVivos()) {
            System.out.println("\n--- TUS BARCOS ---");
            imprimirTablero(humano.getTableroPropio());
            System.out.println();
            System.out.println("--- TUS ATAQUES ---");
            imprimirTablero(humano.getTableroAtaques());

            // 1. Turno del jugador
            int fila, col;
            do {
                fila = Teclado.leerCoordenada("Introduce fila (A-H): ", 'A', 'H');
                col = Teclado.leerCoordenada("Introduce columna (1-8): ", '1', '8');
                if (humano.yaDisparado(fila, col)) {
                    System.out.println("Ya habías disparado ahí. Elige otra casilla.");
                }
            } while (humano.yaDisparado(fila, col));

            boolean aciertoHumano = cpu.recibirDisparo(fila, col);
            humano.registrarAtaque(fila, col, aciertoHumano);
            System.out.println("Tu disparo: " + (aciertoHumano ? "¡TOCADO!" : "¡Agua!"));

            // 2. Turno de la CPU (solo si sigue viva)
            if (cpu.tieneBarcosVivos()) {
                int fCpu, cCpu;
                do {
                    fCpu = r.nextInt(Jugador.getTamano());
                    cCpu = r.nextInt(Jugador.getTamano());
                } while (cpu.yaDisparado(fCpu, cCpu));

                boolean aciertoCpu = humano.recibirDisparo(fCpu, cCpu);
                cpu.registrarAtaque(fCpu, cCpu, aciertoCpu);

                char letraFila = (char) ('A' + fCpu);
                System.out.println(cpu.getNombre() + " dispara a " + letraFila + (cCpu + 1) + ": "
                        + (aciertoCpu ? "¡TOCADO!" : "¡Agua!"));
            }
        }

        // Fin de la partida
        System.out.println("\n===============================");
        if (humano.tieneBarcosVivos()) {
            System.out.println("¡HAS GANADO!");
        } else {
            System.out.println("HA GANADO " + cpu.getNombre().toUpperCase() + ".");
        }

        System.out.println("\nTablero propio " + humano.getNombre() + ":");
        imprimirTablero(humano.getTableroPropio());
        System.out.println("Tablero ataques " + humano.getNombre() + ":");
        imprimirTablero(humano.getTableroAtaques());
        System.out.println("Tablero propio " + cpu.getNombre() + ":");
        imprimirTablero(cpu.getTableroPropio());
        System.out.println("Tablero ataques " + cpu.getNombre() + ":");
        imprimirTablero(cpu.getTableroAtaques());
    }

    private static void imprimirTablero(char[][] tablero) {
        System.out.println("  1 2 3 4 5 6 7 8");
        for (int i = 0; i < tablero.length; i++) {
            System.out.print((char) ('A' + i) + " ");
            for (int j = 0; j < tablero[i].length; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
    }
}