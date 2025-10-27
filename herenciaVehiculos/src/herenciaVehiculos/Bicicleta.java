package herenciaVehiculos;

public final class Bicicleta extends VehiculoSinMotor {
	private final String talla;

	public Bicicleta(String talla, int ruedas, String marca) {
		super(ruedas, marca);
		this.talla = talla;
		System.out.println("La marca de la biciclea es " + marca);
		System.out.println("La talla de la bicicleta " + talla);

	}

	public void acelerar() {
		System.out.println("La bicicleta anda gracias al esfuerzo del humano.");
	}

	public void frenar() {
		System.out.println("La bicicleta frena con el manillar.");

	}

}
