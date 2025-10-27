package vehiculo.areas;

public abstract class Terrestre extends Vehiculo {
	protected int numRuedas;

	public Terrestre(int peso, double capacidad, int numRuedas, int VELOCIDAD_MAX, int RECORRIDO) {
		super(peso, capacidad, VELOCIDAD_MAX, RECORRIDO);
		this.numRuedas = numRuedas;
		System.out.println("Se ha creado un vehículo terrestre.");

	}

}
