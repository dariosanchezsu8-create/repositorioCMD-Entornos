package zoologico.animales;

public abstract class Mamifero extends Animal {

	public Mamifero() {
		this.tieneBranquias = false;
		this.tienePulmones = true;
		this.numAletas = 0;
		this.numPatas = 0;
		
		
		System.out.println("Se ha creado un mamifero.");

	}

	protected abstract void respirar();

}













































































