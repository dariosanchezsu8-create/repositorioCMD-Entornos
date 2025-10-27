package zoologico.instalaciones;

import zoologico.animales.Animal;

public class Jaula extends Instalacion {
	private double espacio;

	public Jaula(double espacio) {
		super(05, "Patio interior");// esto no tiene sentido ya que cada vez que se cree una jaula va tener siempre los mismo datos.
		this.espacio = espacio;
		System.out.println("Esta es la jaula con " + espacio + " m2.");

	}

	public void vivir(Animal unAnimal) {
		System.out.println(unAnimal.getClass()+" vive ahora en la jaula.");
	}

}
