package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio24.clases;

public abstract class CuentaBancaria {
	private String iban;
	protected String titular;
	protected double saldo;
	
	public CuentaBancaria(String iban, String titular, double saldoInicial) {
		this.iban = iban;
		this.titular = titular;
		if (saldoInicial >= 0) {
			saldo = saldoInicial;
		} else {
			saldo = 0;
		}
	}
	
	public final String getIban() {
		return iban;
	}
	
	public final double getSaldo() {
		return saldo;
	}
	
	public final boolean ingresar(double cantidad) {
		if (cantidad > 0) {
			saldo += cantidad;
			return true;
		} else {
			return false;
		}
	}
	
	public boolean retirar (double cantidad) {
		if (cantidad > 0 && saldo >= cantidad) {
			saldo -= cantidad;
			return true;
		} else {
			return false;
		}
	}

	public abstract double calcularInteresAnual();
	
	@Override
	public String toString() {
		return String.format("Cuenta: %s, titular: %s, saldo: %.2f€", iban, titular, saldo);
	}
}
