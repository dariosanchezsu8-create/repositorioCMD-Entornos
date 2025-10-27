package herenciaVehiculos;

public abstract class Vehiculo {
	protected boolean motor;
	protected int numRueda;
	protected final String marca;
	protected boolean matricula;

	public Vehiculo(int ruedas, String marca, boolean motor, boolean matricula) {
		this.marca = marca;
		this.matricula = matricula;
		this.motor = motor;
		this.numRueda = ruedas;
		System.out.println("Se ha creado un vehículo.");

	}

	public abstract void acelerar();

	public abstract void frenar();

}
