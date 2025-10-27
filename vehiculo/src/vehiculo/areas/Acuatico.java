package vehiculo.areas;

public abstract class Acuatico extends Vehiculo {
	protected boolean serSumergible;

	public Acuatico(int peso, double capacidad, int RECORRIDO, int VELOCIDAD_MAX) {
		super(peso, capacidad, RECORRIDO, VELOCIDAD_MAX);
		System.out.println("Se ha creado un vehículo de agua.");

	}

}
