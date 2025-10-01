package TEMA1;
import java.util.Scanner;
public class EjercicioPrácticaBoolean1 {
	
	//Ejercicio: Pedir 2 nº enteros al usuario por teclado
	//true: si los dos nº son distintos o si, al menos uno, es cero.
	  
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num1, num2; 
		
		boolean acierto; 
		
		Scanner teclado=new Scanner(System.in);//Scanner sirve para coger la información que introducimos por teclado
		
		
		System.out.println("Dime el primer número");//Le pido al usuario que introduzca el 1er numero
		
		num1=teclado.nextInt();//
		
		System.out.println("Dime el segundo número");//Le pido al usuario que introduzca el 2º numero
		
		num2=teclado.nextInt();
		
		acierto=(num1!=num2)||(num1==0)||(num2==0); //el boolean es true si num1 es diferente de num2 |(O) num1 es = a 0 |(O) num2 es = a 0
		
		System.out.println(acierto); //Le pido que imprima el resultado del boolean acierto (Si cumple condiciones es true y si no es false)

		teclado.close();
		
		
		
	
	
		
	}

}
