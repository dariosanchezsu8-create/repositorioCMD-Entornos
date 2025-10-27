package zoologico;

import java.util.Scanner;

import zoologico.animales.Animal;
import zoologico.instalaciones.*;
import zoologico.animales.Bocarte;
import zoologico.animales.Congrio;
import zoologico.animales.Delfin;
import zoologico.animales.Perro;
import zoologico.instalaciones.Acuario;
import zoologico.instalaciones.Jaula;
import zoologico.trabajadores.Cuidador;
import zoologico.trabajadores.Empleado;
import zoologico.trabajadores.Limpiador;

public class Aplicacion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Aplicacion unApp = new Aplicacion();

	}

	public Aplicacion() {
		Scanner sc = new Scanner(System.in);
		Perro unPerro = new Perro("Manolin", "golden retriever");
		unPerro.respirar();
		Delfin unDelfin = new Delfin();
		unDelfin.respirar();
		Bocarte unBocarte = new Bocarte("Jose Luis");
		unBocarte.respirar();
		Congrio unCongrio = new Congrio("Manuel");
		unCongrio.respirar();

		// así puedes cambiar el objeto. VIP
		Empleado unEmpleado = new Cuidador();
		Empleado unEmpleado1 = new Limpiador();

		int espacio;

		System.out.println("¿De cuánto espacio quieres de la jaula?");
		espacio = sc.nextInt();
		System.out.println("El espacio elegido es " + espacio);
		Instalacion unaInsta = new Jaula(espacio);
		System.out.println("Y ahora el espacio del acuario.");
		espacio = sc.nextInt();
		System.out.println("Indica ahora el espacio del acuario: " + espacio);
		Instalacion unaInsta1 = new Acuario(espacio);

		unaInsta.vivir(unPerro);

	}
}
