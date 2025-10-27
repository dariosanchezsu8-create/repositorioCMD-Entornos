package ejercicioBluej;

public class TotalMedia {
	 public static void main(String[] args) {
	 int num, total = 0, cuantos = 0; double media;
	 do {
	 System.out.print("Introduce un número (0 para acabar): ");
	 num = MyInput.readInt();
	 if(num != 0) {
	 total += num;
	 cuantos++;
	 }
	 } while(num != 0);
	 media = (double) total / cuantos;
	 System.out.println("Total: " + cuantos + " Media: " + media);
	 }
}
	    
