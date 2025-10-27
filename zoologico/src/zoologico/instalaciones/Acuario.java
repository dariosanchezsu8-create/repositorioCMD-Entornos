package zoologico.instalaciones;

import zoologico.animales.Animal;

public class Acuario extends Instalacion {
	private double superficie;

	public Acuario(double superficie) {
		super(07, "Calle de la constitucion");
		this.superficie = superficie;
		System.out.println("Este es el Acuario con " + superficie + " m3.");

	}

	public void vivir(Animal unAnimal) {

	}

}
