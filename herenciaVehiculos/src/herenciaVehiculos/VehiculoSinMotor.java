package herenciaVehiculos;

public abstract class VehiculoSinMotor extends Vehiculo {

	public VehiculoSinMotor(int ruedas, String marca) {
		super(ruedas, marca, false, false);
		System.out.println("Se ha creado un vehiculo con motor");
		System.out.println("Todos los vehiculos a motor tiene matricula? " + this.matricula);
		System.out.println("Todos los vehiculos a motor tienen motor? " + this.motor);

	}
}
