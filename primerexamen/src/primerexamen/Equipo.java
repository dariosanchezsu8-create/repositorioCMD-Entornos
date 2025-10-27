package primerexamen;

public class Equipo {
	private Teclado unTeclado;
	private Monitor unMonitor;

	public Equipo(int pulgadas, boolean inalambrico) {
		System.out.println("Se esta creando un equipo.");
		unTeclado = new Teclado(inalambrico);
		System.out.println("Se ha creado un teclado inalambrico.");// si pones el valor del atributo estoy diciendo que todos los equipos que se crean tendran las mismas pulgadas y sera inalambrico.
		unMonitor = new Monitor(pulgadas);
		System.out.println("Se ha creado un monitor de unas "+pulgadas+" pulgadas.");
		System.out.println("Se ha creado un equipo. ");

	}

	public void arreglar(Equipo unEquipo) {
		unTeclado.setEstropeado(false);
		unMonitor.setEstropeadoMonitor(false);
	}

	public void setUnTeclado() {
		this.unTeclado = unTeclado;
	}

	public void setUnMonitor() {
		this.unMonitor = unMonitor;
	}

	public Teclado getUnTeclado() {
		return unTeclado;
	}

	public Monitor getUnMonitor() {
		return unMonitor;
	}

	}

