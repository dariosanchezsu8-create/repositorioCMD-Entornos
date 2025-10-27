package vehiculos;

import java.util.Scanner;

public class Aplicacion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Aplicacion unaAplicacion = new Aplicacion ();	
      }

	public Aplicacion (){
		Coche unCoche = new Coche ();
		System.out.println("Un nuevo coche se ha creado.");
		System.out.println("**********");
		
	    Scanner sc = new Scanner(System.in);
	    unCoche.motrarCoche();
	    System.out.println("**********");
	    
	   
	    
	    int kmh;
	    int kmh1;
	    System.out.println("Indica la velocidad que tiene el coche: ");
	    kmh = sc.nextInt();
	    System.out.println("El número indicado es: "+kmh);
	    
	    System.out.println("**********");
	    unCoche.acelerar(kmh);
	    
	    
	    System.out.println("**********");
	    System.out.println("Indica la  que tiene el coche: ");
	    kmh1 = sc.nextInt();
	    System.out.println("El número indicado es: "+kmh);
	    unCoche.decelerar(kmh1);
	    System.out.println("**********");
	
	
	
	
	
	
	
	}
	
	
}
