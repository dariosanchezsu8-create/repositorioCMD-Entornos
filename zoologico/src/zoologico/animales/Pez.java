package zoologico.animales;

public abstract class Pez extends Animal {

	public Pez() {
		this.tieneBranquias = true;
		this.tienePulmones = false;
		this.numAletas = 2;
		this.numPatas = 0;

		System.out.println("Se ha creado un pez.");

	}

	public abstract void respirar();

}
