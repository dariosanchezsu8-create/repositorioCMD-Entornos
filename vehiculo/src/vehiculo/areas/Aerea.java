package vehiculo.areas;

public abstract class Aerea extends Vehiculo {
	protected final double ALTITUD;

	public Aerea(int peso, double capacidad, int VELOCIDAD_MAX, int RECORRIDO) {
		super(peso, capacidad, VELOCIDAD_MAX, RECORRIDO);
		this.ALTITUD = 2000;
		System.out.println("Se ha creado una vehículo aéreo.");

	}

	protected abstract void despegar();

	protected abstract void aterrizar();

}
