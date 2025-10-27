package vehiculos;

public class Coche {
private	int velocidad;
private Motor Motor;

public Coche () {
	velocidad = 0;
	Motor = new Motor();
	
}

public void motrarCoche() {
	System.out.println("El coche una velocidad inicialmente: "+velocidad);
	System.out.println("El coche tiene unas revoluciones de:  "+Motor.getRpm());
}
public void acelerar(int kmh) {
	velocidad = velocidad + kmh;
	Motor.subir(kmh*5);
	System.out.println("El coche tiene una velocidad ahora de: "+ velocidad);
	System.out.println("El coche tiene unas revoluciones ahora de: "+ kmh);
}
public void decelerar(int kmh1) {
	velocidad = velocidad - kmh1;
	Motor.bajar(kmh1*2);
	System.out.println("El coche tiene una velocidad ahora de: "+ velocidad);
	System.out.println("El coche tiene unas revoluciones ahora de: "+kmh1);
}

}
