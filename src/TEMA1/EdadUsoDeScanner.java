package TEMA1;
import java.util.Scanner;
public class EdadUsoDeScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado=new Scanner(System.in); //Con estas órdenes le estoy diciendo al programa que voy a introducir datos por el teclado
		 
		
		int edad, anio; //declaro 2 variables de tipo integer edad y año
		
		
		System.out.println("Dime tu año de nacimiento");
		anio=teclado.nextInt(); /*Con este comando le decimos al programa que debemos introducir nuestro año de nacimiento para continuar
		con la ejecución del programa*/
		
		System.out.println(anio); //Con este Syso le decimos al programa que imprima el año de nacimiento que hemos introducido previamente
		
		edad=2025-anio;
		
		System.out.println("tienes "+edad+ " años");
		
		edad++;
		
		System.out.println("El año que viene tendrás "+edad);
		
		teclado.close();
		
		
	}

}
