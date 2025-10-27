package vueloaviones;

import java.util.Scanner;

public class Aplicacion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Aplicacion unaAplicacion = new Aplicacion();
      
	}

    public Aplicacion() {
       Avion unAvion = new Avion ("Emirates",200,"Amarillo");   
       System.out.println("Se ha creado un avión con sus respectivo motor y con las siguientes características:");
       unAvion.mostrarAvion();
       System.out.println("**************");
       
       System.out.println("El avión esta parado en la pista preparado para despegar.");
       System.out.println("**************");

       
       int acelerar;
       int decelerar;
       Scanner sc = new Scanner (System.in);
       
       
       unAvion.acelerarAvion2(100);
       System.out.println("**************");
       
       System.out.println("El avión sigue acelerando.");
       unAvion.acelerarAvion2(250);
       System.out.println("**************");
       
       System.out.println("¿Cuánta velocidad quieres para despegar? ");
       acelerar = sc.nextInt();
       System.out.println("El numero solicitado es: "+acelerar);
       System.out.println("**************");
       
       unAvion.acelerarAvion(acelerar);
       System.out.println("El avión esta despegando.");
       System.out.println("**************");
       
       System.out.println("El avión se esta acercando a su destino.");
       System.out.println("Comienza a frenar.");
       unAvion.decelerarAvion2(250);
       System.out.println("**************");
       
       System.out.println("Sigue frenando.");
       unAvion.decelerarAvion2(400);
       System.out.println("**************");
       
       System.out.println("¿Cuánta velocidad quieres frenar para aterrizar? ");
       decelerar = sc.nextInt();
       System.out.println("El numero solicitado es: "+decelerar);
       System.out.println("**************");
       
       unAvion.decelerarAvion(decelerar);
       System.out.println("El avion se esta preparando para aterrizar.");
       System.out.println("**************");
       
       unAvion.imprimirAvion();
       System.out.println("**************");
       
       System.out.println("El avión ya esta aparacado.");
       System.out.println("**************");
       
       unAvion.setColor("Negro");
       System.out.println("**************");

}
		
}
