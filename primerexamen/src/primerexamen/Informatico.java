package primerexamen;

public class Informatico {

	public void repararEquipo(Equipo unEquipo) {
		unEquipo.arreglar(unEquipo);
		System.out.println("El equipo se esta arreglando por el informatico.");
	}

	public void sustituir(Equipo unEquipo, Teclado unTeclado) {
		unEquipo.setUnTeclado();
		System.out.println("Se ha cambiado el teclado por otro nuevo.");
	}

	public void sustituir(Equipo unEquipo) { // que sustituye un equipo y dentro de este un teclado
		unEquipo.setUnMonitor();
		System.out.println("Se ha creado un nuevo monitor.");

	}
	
	public void cambiar(Equipo unEquipo,Teclado otroTeclado) {
		unEquipo.setUnTeclado();
		System.out.println("Se ha creado un nuevo teclado.");
		
	}
}
