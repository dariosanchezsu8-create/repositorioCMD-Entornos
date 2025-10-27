package herenciaVehiculos;

public abstract class VehiculoMotor extends Vehiculo {
	protected int potencia;

	public VehiculoMotor(int ruedas, String marca, int potencia) {
		super(ruedas, marca, true, true);
		this.potencia = potencia;
		System.out.println("Se ha creado un vehiculo con motor");
		System.out.println("Todos los vehiculos a motor tiene matricula? " + this.matricula);
		System.out.println("Todos los vehiculos a motor tienen motor? " + this.motor);

	}

}
