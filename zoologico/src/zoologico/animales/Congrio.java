package zoologico.animales;

public final class Congrio extends Pez {
	private final String nombre;

	public Congrio(String unNombre) {
		this.nombre = unNombre;
		this.numAletas = 2;
		System.out.println("Se ha creado un congrio con " + numAletas + " y su nombre es " + nombre);

	}

	public void respirar() {
		System.out.println("El congrio respira por las branquias.");

	}

}
