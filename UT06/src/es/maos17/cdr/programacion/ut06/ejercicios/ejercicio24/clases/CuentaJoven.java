package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio24.clases;

public final class CuentaJoven extends CuentaCorriente {
	private double bonificacionAnual;
	
	public CuentaJoven(String iban, String titular, double saldoInicial, double limiteDescubierto, double bonificacionAnual) {
		super(iban, titular, saldoInicial, limiteDescubierto);
		this.bonificacionAnual = bonificacionAnual;
	}
	
	@Override
	public double calcularInteresAnual() {
		return saldo > 0 ? bonificacionAnual : 0.0;
	}
	
	@Override
	public String toString() {
		return String.format("%s, bonificación anual: %.2f€", super.toString(), bonificacionAnual);
	}
}
