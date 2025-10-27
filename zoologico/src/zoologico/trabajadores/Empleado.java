package zoologico.trabajadores;

import zoologico.animales.Animal;

public class Empleado {
// puede no ser abstracto porque hay empleados que no pueden desempeñar una funcion.
	protected String nombre;

	public Empleado(String unNombre) {
		this.nombre = unNombre;
	}

	public final void alimentar(Animal unAnimal) {
		System.out.println(super.nombre + " esta limpiando al bocarte.");
	}
}
