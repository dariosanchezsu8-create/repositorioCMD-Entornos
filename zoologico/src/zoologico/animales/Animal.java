package zoologico.animales;

public abstract class Animal {
	protected int numAletas;
	protected int numPatas;
	protected boolean tienePulmones;
	protected boolean tieneBranquias;

	public Animal() {

		System.out.println("Se crea un animal.");

	}

	protected abstract void respirar();

}
