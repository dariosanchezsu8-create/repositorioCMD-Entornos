package herenci;

import java.util.Scanner;

import herenciaVehiculos.Vehiculo;

public class Aplicacion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Aplicacion unaApp = new Aplicacion();
	}

	public Aplicacion() {
		Scanner sc = new Scanner(System.in);
		String marca;
		int ruedas;
		System.out.println("Indica la marca y el número de ruedas del vehículo:");
		marca = sc.next();
		ruedas = sc.nextInt();
		System.out.println("La marca indicada es " + marca + " y el numero de ruedas del vehículo " + ruedas);
		Vehiculo unvehi = new Vehiculo(ruedas, marca, true, true);
		System.out.println("La marca del vehículo es " + marca + " y ruedas " + ruedas);

	}

}
