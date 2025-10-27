package prueba2;

public class Jugador {
 private String nombre;
 private int puntosDeVida, puntosDeMagia;
    
    //Método Constructor
 
    public Jugador (String nombre) {
  
       nombre = unnombre;
       puntosDeVida = 100;
       puntosDeMagia = 100;
     }
   public atacar(JugadorUno jugadorDos, int puntosAtaque);´{
      jugadorUno.puntosDeVida=jugadorUno.puntosDeVida-puntosDeAtaque;
      
   }
public void mostrarEstado() {
	System.out.println("**Jugador "+nombre+"**");
	System.out.println("**Vida "+puntosDevida+"**");
	System.out.println("*Magia: "+puntosDeMagia+"**");
	System.out.println("****");
}
}



