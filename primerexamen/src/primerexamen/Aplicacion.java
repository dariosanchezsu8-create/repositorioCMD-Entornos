package primerexamen;

public class Aplicacion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Aplicacion unaAplicacion = new Aplicacion();
	}

	public Aplicacion() {
		Informatico unInformatico = new Informatico();
		Teclado otroTeclado = new Teclado(false);
		Equipo unEquipo = new Equipo(21,true);
		System.out.println("***********");
		//tendriamos que crear el teclado porque se va crear otro nuevo.
		// los que creamos en equipo son los que se reparar que van a ser sustituidos por los nuevos.

		unInformatico.repararEquipo(unEquipo);
		System.out.println("***********");
		unInformatico.cambiar(unEquipo, otroTeclado);
		System.out.println("***********");
	}

}
