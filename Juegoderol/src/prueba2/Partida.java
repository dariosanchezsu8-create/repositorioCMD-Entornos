package prueba2;

import java.util.Scanner;

public class Juego {
	// Crear Objetos
	
	public Partida() {
		Jugador jugadorUno=new Jugador ("Luisa");
		Jugador jugadorDos=new Jugador ("José");
		
		jugadorUno.mostrarEstado();
		jugadorDos.mostrarEstado();
		
		jugadorUno.atacar(jugadorDos, 10);
		
		jugadorUno.mostrarEstado();
		jugadorDos.mostrarEstado();
		
	}
  public static void main(String[] args);{
  Partida unaPartida=new Partida();
  }
  
   
}


int maximoRefrescos, maximoGominolas;
Scanner teclado = new Scanner(System.in);
System.out.println("Introduce un numero entero:");
 maximoRefrescos = teclado.nextInt();
System.out.println("Has introducido el numero:");
maximoGominolas=teclado.nextInt();

