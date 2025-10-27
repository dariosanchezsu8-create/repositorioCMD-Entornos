package vehiculo.areas;

public final class Moto extends Terrestre {

	public Moto(int peso, double capacidad, int numRuedas, int VELOCIDAD_MAX, int RECORRIDO) {
		super(peso, capacidad, numRuedas, VELOCIDAD_MAX, RECORRIDO);
		System.out.println("Se ha creado una moto.");
	}

	protected void moverMetros() {

	}

	protected void detener() {

	}

}
