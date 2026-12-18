package es.maos17.cdr.programacion.ut06.ejercicios.ejercicio26.logistica;

public abstract class Vehiculo implements Localizable{
	private static final TipoCombustible TIPO_COMBUSTIBLE_DEFECTO = TipoCombustible.ELECTRICO;
	private static final int POTENCIA_DEFECTO = 130;
	
	private final String matricula;
	private final String marca;
	private final int capacidadMaxKg;
	private Motor motor;
	private Conductor conductor;
	private String coordenadasGPS;

	public Vehiculo(String matricula, String marca, int capacidadMaxKg, Motor motor, Conductor conductor, String coordenadasGPS) {
		
		this.matricula = matricula;
		this.marca = marca;
		this.capacidadMaxKg = capacidadMaxKg;
		// Nos dicen que todo vehículo necesita obligatoriamente un motor. Al no poder todavía lanzar excepciones, 
		// utilizaremos una configuración de motor por defecto (eléctrico, para ser más ecológicos)
		this.motor = (motor != null) ? motor : new Motor(TIPO_COMBUSTIBLE_DEFECTO, POTENCIA_DEFECTO);
		this.conductor = conductor;
		this.coordenadasGPS = coordenadasGPS;
	}
	
	public Vehiculo(String matricula, String marca, int capacidadMaxKg, Motor motor, String coordenadasGPS) {
		this(matricula, marca, capacidadMaxKg, motor, null, coordenadasGPS);
	}

	public Motor getMotor() {
		return motor;
	}

	public void setMotor(Motor motor) {
		// Si envían un motor a null mantenemos el actual (nunca dejamos un vehículo sin motor)
		if (motor != null) {
			this.motor = motor;
		}
	}

	public Conductor getConductor() {
		return conductor;
	}

	public void setConductor(Conductor conductor) {
		this.conductor = conductor;
	}

	public String getMatricula() {
		return matricula;
	}

	public String getMarca() {
		return marca;
	}

	public int getCapacidadMaxKg() {
		return capacidadMaxKg;
	}
	
	@Override
	public String obtenerCoordenadas() {
		return coordenadasGPS;
	}
	
	public void setCoordenadas(String coordenadasGPS) {
		if (coordenadasGPS != null && !coordenadasGPS.isBlank()) {
			this.coordenadasGPS = coordenadasGPS;
		}
	}

	@Override
	public String toString() {
		// Usamos getClass().getSimpleName() para que las subclases directas sin atributos propios
		// (Camion y Furgoneta) no tengan que sobrescribir toString(). Las que sí añaden atributos,
		// como FurgonetaIsoterma, lo sobrescriben y reutilizan este texto con super.toString().
		String infoConductor = (conductor != null) ? conductor.toString() : "Sin asignar";
		return String.format("%s: %s [%s] - Carga máx.: %d kg | Motor: %s | Conductor: %s | GPS: %s",
				getClass().getSimpleName(), marca, matricula, capacidadMaxKg, motor, infoConductor, coordenadasGPS);
	}
	
}
