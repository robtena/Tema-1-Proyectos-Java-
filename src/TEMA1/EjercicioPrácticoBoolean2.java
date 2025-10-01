package TEMA1;

import java.util.Scanner;

public class EjercicioPrácticoBoolean2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		//Ejercicio: Pedir 2 numeros al usuario por teclado y devolver true si uno es múltiplo del otro.
		
		int num1, num2; 
		
		boolean múltiplo; 
		
		Scanner teclado=new Scanner(System.in);//Scanner sirve para coger la información que introducimos por teclado
		
		
		System.out.println("Dime el primer número");//Le pido al usuario que introduzca el 1er numero
		
		num1=teclado.nextInt();//
		
		System.out.println("Dime el segundo número");//Le pido al usuario que introduzca el 2º numero
		
		num2=teclado.nextInt();
		
		múltiplo=((num1%num2==0)||(num2%num1==0)) && (num1!=0)&&(num2!=0); //&& es Y, || es O
		
		System.out.println(múltiplo);
		
		teclado.close();
		
		
	}

}
