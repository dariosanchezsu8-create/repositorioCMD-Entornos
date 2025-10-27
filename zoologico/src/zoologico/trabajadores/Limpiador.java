package zoologico.trabajadores;

import zoologico.animales.Animal;

public final class Limpiador extends Empleado {

	public Limpiador() {
		super("Rodrigo");
		System.out.println("El nombre del trabajador es " + nombre);
	}

	public final void limpiar(Animal unAnimal) {
		System.out.println("El trabajador esta limpiando al perro .");

	}

}
