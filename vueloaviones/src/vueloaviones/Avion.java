package vueloaviones;

public class Avion {
	private String color;
	private int velocidad;
	private String compañia;
	private int numeroPersonas;
	private final Motor unMotor;
	
	
public Avion(String unaCompañia, int numeroPersonas,String unColor) {
	this.compañia = unaCompañia;
	this.velocidad = 0;
	unMotor = new Motor(97000);
	this.numeroPersonas = numeroPersonas;
	color = unColor;
	
}


public void mostrarAvion() {
	System.out.println("El avión tiene una velocidad inicial de: "+this.velocidad+" km/h");
	System.out.println("El avión tiene una revoluciones de: "+unMotor.getRpm());
	System.out.println("El avion es de color: "+color);
	System.out.println("El avión contiene unas: "+this.numeroPersonas+" personas "+" y pertenece a la compañía "+this.compañia);

}
	
public void acelerarAvion(int kmh) {
	this.velocidad +=kmh;
	unMotor.subirRevoluciones(kmh*250);
    System.out.println("El avión tiene una velocidad de: "+velocidad+" km/h");
    System.out.println("El avión tiene unas revoluciones de:"+unMotor.getRpm());
    
}

public void acelerarAvion2(int kmh) {
	this.velocidad +=kmh;
	unMotor.subirRevoluciones(kmh*250);
    System.out.println("El avión tiene una velocidad de: "+velocidad+" km/h");
    System.out.println("El avión tiene unas revoluciones de:"+unMotor.getRpm());

}

public void decelerarAvion2(int kmh) {
	this.velocidad -= kmh;
	unMotor.bajarRevoluciones(kmh*100);
	System.out.println("La velocidad actual del avión es de: "+velocidad+" km/h");
	System.out.println("Las revoluciones del avion son: "+unMotor.getRpm());
	
}	

public void decelerarAvion(int kmh) {
	this.velocidad -= kmh;
	unMotor.bajarRevoluciones(kmh*100);
	System.out.println("La velocidad actual del avión es de: "+velocidad+" km/h");
	System.out.println("Las revoluciones del avion son: "+unMotor.getRpm());
	
}	

public void imprimirAvion() {
	System.out.println("El avión acaba de aterrizar a una velocidad de: "+this.velocidad);
	System.out.println("Las revoluciones actuales del avión son: "+unMotor.getRpm());
	
}

public void setColor(String unColor) {
	color = unColor;
	System.out.println("El avión lo van a pintar de color: "+unColor);
	
}

}
