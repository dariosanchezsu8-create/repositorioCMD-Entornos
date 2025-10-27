package vehiculos;

public class Motor {
private int rpm;

public Motor() {
	this.rpm = 0;
	
}

public void subir(int masRpm) {
	rpm = rpm + masRpm ;
	
}
	
public void bajar(int menosRpm) {
	rpm = rpm - menosRpm;
	
}
	
public int getRpm() {
	return rpm;
}
}
