package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio24.clases;

public class CuentaAhorro extends CuentaBancaria {
	private static final double COMISION = 1.5;
	
	private double tipoInteres;
	
	public CuentaAhorro(String iban, String titular, double saldoInicial, double tipoInteres) {
		super(iban, titular, saldoInicial);
		this.tipoInteres = tipoInteres;
	}
	
	@Override
	public double calcularInteresAnual() {
		return saldo * (tipoInteres / 100);
	}

	@Override
	public boolean retirar(double cantidad) {
		if (cantidad > 0 && saldo >= (cantidad + COMISION)) {
			saldo -= (cantidad + COMISION);
			return true;
		}
		return false;
	}
	
	@Override
	public String toString() {
		return String.format("%s, tipo de interés: %.2f%%", super.toString(), tipoInteres);
	}
	
	/*
	@Override
	public boolean ingresar(double cantidad) {
		return true;
	}
	*/
	// No se puede sobrescribir por tener el método el modificador final que lo impide
}
