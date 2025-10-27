package semaforo;

public class Bombilla {
 private String color;
 private Boolean encendida;
 
 public Bombilla(String unColor, Boolean unEncendido) {
	this.color = unColor;
	this.encendida = true;
	this.encendida = false;
	
 }
 
 public void mostrarEstado() {
	 System.out.println("La bombilla esta apagada.");
	 System.out.println("La bombilla puede estar "+true +" o "+false);
	 
 }
 
 public void encenderBombilla() {
	 this.encendida = true;
	 this.encendida = false;
 }
 
 public void apagarBombilla() {
	 this.encendida = false;
	 this.encendida = false;
}
 
public String getColor() {
	return color;
	
	
}
 
 
}
