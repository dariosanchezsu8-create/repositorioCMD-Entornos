package animalesbasicos;

public class Aplicacion {
	
	
	public Aplicacion () {
	Gato unGato=new Gato();
    
	unGato.mostrarEstado();
	unGato.comer(unGato,500);
	unGato.mostrarEstado2();
	
	
	unGato.setnombre("Maria");
	unGato.imprimirGato();
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub	
			
		Aplicacion miAplicacion = new Aplicacion () {
		
	}

}
