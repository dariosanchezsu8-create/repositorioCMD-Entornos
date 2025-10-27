package vueloaviones;

public class Motor {
  private int potencia;
  public void setPotencia(int potencia) {
	this.potencia = potencia;
}

  public void setRpm(int rpm) {
	this.rpm = rpm;
  }

  private int rpm;


public Motor(int unaPotencia) {
	this.rpm = 0;
	this.potencia = unaPotencia;
	
}

public void subirRevoluciones(int rpm) {
	this.rpm += rpm;
	
}
	
public void bajarRevoluciones(int rpm) {
	this.rpm -= rpm; 
	
}

public int getPotencia() {
	return potencia;
	
}
	
public int getRpm() {
	return rpm;

}
	
}
