package vehiculo.areas;

public abstract class Vehiculo {
	protected int peso;
	protected double capacidad;
	protected final int VELOCIDAD_MAX;
	protected final int RECORRIDO;

	public Vehiculo(int peso, double capacidad, int VELOCIDAD_MAX, int RECORRIDO) {
		this.peso = peso;
		this.capacidad = capacidad;
		this.VELOCIDAD_MAX = VELOCIDAD_MAX;
		this.RECORRIDO = RECORRIDO;
		System.out.println("Se ha creado un vehículo.");
	}

	protected abstract void moverMetros();

	protected abstract void detener();

}
