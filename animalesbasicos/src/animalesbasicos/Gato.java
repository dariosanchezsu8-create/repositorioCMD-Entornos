package animalesbasicos;

public class Gato {
	private String nombre;
	private int pesoInicial;
	public int comida;

	// constructor que crea gato sin nombre y con peso cero
	public Gato (String unGato) {
		nombre = unGato;
		pesoInicial=3200;
		imprimirGato ();
		
	}

	public Gato (String unNombre, int pesoInicial2) {
		nombre = unNombre;
		pesoInicial = pesoInicial2;
	}
	public void imprimir2() {
		
	}
	
	
     
	public void imprimirGato() {
		System.out.println("El gato se llama:" +nombre);
		System.out.println("El peso inicial del gato es:" +pesoInicial +"g");
	}
	
	
	//metodo para alimentar un gato.
	public void comer(String unGato, int comida) {
		pesoInicial=pesoInicial + comida;
	}
	public void mostrarEstado2(int Comida) {
		System.out.println("El gato ahora pesa:"+pesoInicial);
		
	}
		
		public String setnombre(String unNombre) {
		return unNombre;
		}
		
	    public int set() {
	    	return comida;
	    
	    }
	 }
