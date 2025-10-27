package primerexamen;

public class Monitor {
	private final int pulgadas;
	private boolean estropeadoMonitor;

	public Monitor(int unapulgada) { // que tiene que tener cuando se crea el objeto.
		// No puedes poner estropeado porque se supone que cuando vreas el objeto siempre funciona bn,
		this.pulgadas = unapulgada;
		this.estropeadoMonitor = false;

	}

	public int getPulgadas() {
		return pulgadas;
// no se puede poner set pulgadas porque pusimos en el atributos final entonces no tiene sentido q se cambia porque es un atributo fijo.
		
	}

	public void setEstropeadoMonitor(boolean estropeadoMonitor) {
		this.estropeadoMonitor = estropeadoMonitor;
		System.out.println("El monitor puede cambiar de estado");

	}

	public Boolean getEstropeadoMonitor() {
		return estropeadoMonitor;

	}

}
