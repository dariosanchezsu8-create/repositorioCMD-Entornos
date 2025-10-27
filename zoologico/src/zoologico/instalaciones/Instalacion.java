package zoologico.instalaciones;

import zoologico.animales.Animal;

public abstract class Instalacion {
	protected String ubicacion;
	protected int Id;

	public Instalacion(int Id, String ubicacion) {
		this.Id = Id;
		this.ubicacion = ubicacion;
		System.out.println("Se ha creado una nueva instalación en el zoo.");
		System.out.println("Se ha creado en el/la " + ubicacion + " y con un numero de idenficación de " + Id);

	}

	protected String getUbicacion() {
		return ubicacion;
	}

	protected void setUbicacion(String ubicacion) {
		this.ubicacion = ubicacion;
	}

	protected int getId() {
		return Id;
	}

	protected void setId(int id) {
		Id = id;
	}

	public abstract void vivir(Animal unAnimal);
	
}
