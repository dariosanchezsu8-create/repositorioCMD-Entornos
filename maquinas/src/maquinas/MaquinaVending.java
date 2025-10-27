package maquinas;

public class MaquinaVending {
	private final int capacidadMaxGominolas; 
	private final int capacidadMaxRefrescos;
    private int numeroRefrescos;
    private int numeroGominolas;
	
	
	
public MaquinaVending (int maxGominolas, int maxRefrescos) { 
    capacidadMaxRefrescos = maxRefrescos;
    capacidadMaxGominolas = maxGominolas;
    numeroRefrescos = 0;
    numeroGominolas = 0;
    
}

public void rellenarPorCompleto() {
    numeroRefrescos = capacidadMaxRefrescos;
    numeroGominolas = capacidadMaxGominolas;
    
}
public int getNumeroGominolas() {
	return numeroGominolas;
}

public void setNumeroGominolas(int numeroGominolas) {
	this.numeroGominolas = numeroGominolas;
}

public void rellenarGominolas(int rellenadoGominola) {
    numeroGominolas = numeroGominolas + rellenadoGominola;
    System.out.println("La maquina se ha rellenado"+numeroGominolas+"gominolas+");
}
public void rellenarRefrescos(int rellenadoRefrescos) {
	numeroRefrescos = numeroRefrescos + rellenadoRefrescos;
	System.out.println("La maquina se ha rellenado:"+numeroRefrescos+"refrescos");
}
public void imprimirEstado() {
	System.out.println("La maquina tiene en total:"+numeroRefrescos+"y" +numeroGominolas);
}
public void venderRefresco(int vendidoRefresco) {
	numeroRefrescos = numeroRefrescos - vendidoRefresco;
	System.out.println("Se han vendido:"+ vendidoRefresco);
	System.out.println("Quedan:"+numeroRefrescos +"refrescos");
}
public void venderGominola(int vendidoGominola) {
	numeroGominolas = numeroGominolas - vendidoGominola;
	System.out.println("Se han vendido:"+ vendidoGominola);
	System.out.println("Quedan:"+numeroGominolas +"gominolas");
	
}

public void imprimir() {
	System.out.println("La maquina tiene:"+numeroRefrescos+"refrescos");
	System.out.println("La maquina tiene:"+numeroGominolas+"gominolas");
}

}
