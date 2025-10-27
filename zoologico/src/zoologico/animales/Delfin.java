package zoologico.animales;

public final class Delfin extends Mamifero {

	public Delfin() {
		this.numAletas = 3;
		this.tieneBranquias = true;
		System.out.println("Se ha creado un delfín con " + numAletas + " aletas.");

	}

	public void respirar() {
		System.out.println("El delfin respira por el espiráculo;");

	}

}
