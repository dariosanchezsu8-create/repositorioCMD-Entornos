package semaforo;

public class Semaforo {
     private Bombilla verdeBombilla;
     private Bombilla rojaBombilla;
	
public Semaforo() {
	verdeBombilla = new Bombilla("Verde", true);
	rojaBombilla = new Bombilla("Roja", false);
}

public void darPaso() {
	verdeBombilla.encenderBombilla();
    rojaBombilla.apagarBombilla();
  
}






}



