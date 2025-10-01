package TEMA1;
import java.util.Scanner;
public class ParImparBoolean {



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner teclado=new Scanner(System.in);
		 
		int numero;
		boolean EsPar;
		
		System.out.println("Dime un número");
		
		numero=teclado.nextInt();//Comando que se usa para introducir información, en este caso un número por el teclado de la consola
		//y que el numero que yo meta se asigne a la variable numero
		
		EsPar=((numero%2)==0); //El booleano solo tiene 2 valores, true or false, 
		//Aquí le estoy diciendo al programa que EsPar es igual nº introducido por mi (5) si al dividirlo por 2 el resultado de cero
		//entonces significa que es par
		
		System.out.println("¿Es par? "+EsPar);
		
		teclado.close();

	}

}
