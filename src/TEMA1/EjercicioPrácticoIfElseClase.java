package TEMA1;
import java.util.Scanner;
public class EjercicioPrácticoIfElseClase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/* Pedir 2 números al usuario e indicar cuál es mayor*/
		 
		Scanner sc=new Scanner (System.in); //
		
		int num1,num2;
		
		System.out.println("Dime un número");
		
		num1=sc.nextInt();
		
		System.out.println("Dime otro número");
		
		num2=sc.nextInt();
		
		if(num1>num2) {
			System.out.println("El primer número es mayor que el segundo");
		} else if (num1<num2) {
			System.out.println("El primer número es menor que el segundo");
			
		} else {
			System.out.println("Los dos números son iguales");
			
			sc.close();
		}
	
		
		
		
		
		
		
		
		
		
	}

}
