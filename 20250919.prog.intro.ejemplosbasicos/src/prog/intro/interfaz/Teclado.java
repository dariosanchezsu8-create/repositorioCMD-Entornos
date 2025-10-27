package prog.intro.interfaz;

import java.util.Scanner;

public class Teclado {
	
	public String leerString() {
		return new Scanner(System.in).nextLine();
	}
	
	public int leerEntero() {
		return new Scanner(System.in).nextInt();
	}
	
	public float leerFlotante() {
		return new Scanner(System.in).nextFloat();
	}

}
