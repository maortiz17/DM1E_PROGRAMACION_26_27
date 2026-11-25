package es.maos17.cdr.programacion.ut04.ejercicios.arrays2d.ejercicio07;

import java.util.Random;

public class Jugador {
    private static final int TAMANO = 8;
    private static final int[] BARCOS = {4, 3, 2};

    private char[][] tableroPropio;
    private char[][] tableroAtaques;
    private String nombre;

    public Jugador(String nombre) {
        tableroPropio = new char[TAMANO][TAMANO];
        tableroAtaques = new char[TAMANO][TAMANO];
        inicializarTableros();
        colocarFlota(BARCOS);
        
        if (nombre != null && !nombre.isEmpty()){
            this.nombre = nombre;
        } else {
            this.nombre = "Jugador";
        }
    }

    private void inicializarTableros() {
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
                tableroPropio[i][j] = '~';
                tableroAtaques[i][j] = '~';
            }
        }
    }

    private void colocarFlota(int[] barcos){
        Random rnd = new Random();

        for (int barco : barcos){
            boolean colocado = false;
            while (!colocado){
                boolean horizontal = rnd.nextBoolean();
                int fila, columna;
                if (horizontal){
                    fila = rnd.nextInt(TAMANO);
                    columna = rnd.nextInt(TAMANO - barco + 1);
                } else {
                    fila = rnd.nextInt(TAMANO - barco + 1);
                    columna = rnd.nextInt(TAMANO);
                }
                if (puedeColocar(fila, columna, barco, horizontal)){
                    for (int i = 0; i < barco; i++){
                        int f = horizontal ? fila : fila + i;
                        int c = horizontal ? columna + i : columna;
                        tableroPropio[f][c] = 'B';
                    }
                    colocado = true;
                }
            }
        }
    }

    public boolean recibirDisparo(int fila, int columna){
        if (tableroPropio[fila][columna] == 'B'){
            tableroPropio[fila][columna] = 'X';
            return true;
        } else {
            tableroPropio[fila][columna] = 'O';
            return false;
        }
    }

    public void registrarAtaque(int fila, int columna, boolean tocado){
        tableroAtaques[fila][columna] = tocado ? 'X' : 'O';
    }

    public boolean yaDisparado(int fila, int columna) {
        return tableroAtaques[fila][columna] != '~';
    }

    public boolean tieneBarcosVivos(){
        for (int f = 0; f < tableroPropio.length; f++){
            for (int c = 0; c < tableroPropio[f].length; c++){
                if (tableroPropio[f][c] == 'B'){
                    return true;
                }
            }
        }
        return false;
    }

    private boolean puedeColocar(int fila, int columna, int barco, boolean horizontal) {
        int filaFinal = horizontal ? Math.min(TAMANO - 1, fila + 1) : Math.min(TAMANO - 1, fila + barco);
        int columnaFinal = horizontal ? Math.min(TAMANO - 1, columna + barco) : Math.min(TAMANO - 1, columna + 1);

        for (int f = Math.max(0, fila -1); f <= filaFinal; f++){
            for (int c = Math.max(0, columna -1); c <= columnaFinal; c++){
                if (tableroPropio[f][c] == 'B'){
                    return false;
                }
            }
        }
        return true;
    }
    
    public static int getTamano() {
        return TAMANO;
    }

    public String getNombre() {
        return nombre;
    }

    public char[][] getTableroPropio() {
        return copiarTablero(tableroPropio);
    }

    public char[][] getTableroAtaques() {
        return copiarTablero(tableroAtaques);
    }

    private char[][] copiarTablero(char[][] original) {
        char[][] copia = new char[TAMANO][TAMANO];
        for (int f = 0; f < TAMANO; f++) {
            for (int c = 0; c < TAMANO; c++) {
                copia[f][c] = original[f][c];
            }
        }
        return copia;
    }
}