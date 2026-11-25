package es.maos17.cdr.programacion.ut04.ejercicios.arrays.ejercicio23;

public class RegistroDia {
    public static final int OBJETIVO_PASOS = 10000;

    private int pasos;
    private double distanciaKm;
    private boolean objetivoCumplido;

    public RegistroDia(int pasos, double distanciaKm) {
        actualizar(pasos, distanciaKm);
    }

    public void actualizar(int pasos, double distanciaKm) {
        this.pasos = Math.max(0, pasos);
        this.distanciaKm = Math.max(0.0, distanciaKm);
        this.objetivoCumplido = this.pasos >= OBJETIVO_PASOS;
    }

    public int getPasos() {
        return pasos;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public boolean isObjetivoCumplido() {
        return objetivoCumplido;
    }
}
