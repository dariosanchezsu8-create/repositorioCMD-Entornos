package zoologico.instalaciones;

import zoologico.animales.Animal;

public class Parque extends Instalacion {
	private double superficie;

	public Parque(double superficie) {
		super(10, "Acceso A");

		this.superficie = superficie;
		System.out.println("Este es el parque con " + superficie + " m3.");

	}

	public void vivir(Animal unAnimal) {
		System.out.println("Es de la clase " + unAnimal.getClass());

	}

}
