package zoologico.animales;

public final class Perro extends Mamifero {
	protected String raza;
	protected String nombre;
	private boolean estaLimpio;

	public Perro(String unNombre, String raza) {
		this.nombre = unNombre;
		this.raza = raza;
		System.out.println("Se ha creado un perro.");
		System.out.println("El perro se llama " + unNombre);
		System.out.println("El perro es de la raza " + raza);

	}

	public final void respirar() {
		System.out.println("El perro respira por los pulmones.");

	}

	public void limpiar() {
		this.estaLimpio = true;
		System.out.println("El perro esta limpio.");

	}

}
