package zoologico.animales;

public final class Bocarte extends Pez {
	private String nombre;
	private boolean estaCuidado;

	public Bocarte(String unNombre) {
		this.nombre = unNombre;
		System.out.println("El bocarte se llama " + unNombre);

	}

	public void respirar() {
		System.out.println("El bocarte respira por las branquias.");

	}

	public void cuidar() {
		this.estaCuidado = true;
		System.out.println("El bocarte ahora esta en buenas manos.");

	}
}
