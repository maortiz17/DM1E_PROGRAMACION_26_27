package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio24.clases;

public class CuentaCorriente extends CuentaBancaria {
	private double limiteDescubierto;
	
	public CuentaCorriente(String iban, String titular, double saldoInicial, double limiteDescubierto) {
		super(iban, titular, saldoInicial);
		this.limiteDescubierto = Math.max(0, limiteDescubierto);
	}
	
	@Override
	public double calcularInteresAnual() {
		// Sin generación de intereses
		return 0.0;
	}
	
	@Override
	public boolean retirar(double cantidad) {
		if (cantidad > 0 && (saldo - cantidad) >= -limiteDescubierto) {
			saldo -= cantidad;
			return true;
		}
		return false;
	}
	
	@Override
	public String toString() {
		return String.format("%s, límite descubierto: %.2f€", super.toString(), limiteDescubierto);
	}

}
