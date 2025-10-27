package primerexamen;

public class Teclado {
	private final boolean inalambrico;
	private Boolean estropeado;

	public Teclado(Boolean inalambrico) { // que tiene que tener cuando se crea el objeto.
		// no tiene sentido poner esta estropeado porque cuando se crea siempre funciona bn
		this.inalambrico = false;
		this.estropeado = false;
	

	}

	public boolean getInalambrico() {
		return inalambrico;
	}

	public boolean getEstroepado() {
		return estropeado;

	}

	public void setEstropeado(boolean estropeado) {
		this.estropeado = estropeado;
		System.out.println("El teclado puede funcionar o no.");
	}

}
