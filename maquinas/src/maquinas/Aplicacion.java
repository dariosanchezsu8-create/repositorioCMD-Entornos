package maquinas;

import java.util.Scanner;

public class Aplicacion {

	public Aplicacion () {
		int maximoRefrescos, maximoGominolas;
	Scanner teclado = new Scanner(System.in);
		System.out.println("Introduce un numero entero:");
		 maximoRefrescos = teclado.nextInt();
		System.out.println("Has introducido el numero:"+maximoRefrescos);
		maximoGominolas=teclado.nextInt();	
    MaquinaVending unaMaquina = new MaquinaVending (10,20);
		unaMaquina.imprimir();
		unaMaquina.rellenarPorCompleto();
		unaMaquina.rellenarGominolas(10);
		unaMaquina.rellenarRefrescos(10);
		unaMaquina.imprimir();
		unaMaquina.venderRefresco(maximoRefrescos);
		unaMaquina.venderGominola(maximoGominolas);
		unaMaquina.imprimirEstado();
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
  
	Aplicacion unaAplicacion = new Aplicacion ();
				
		
		
		
	}

}
