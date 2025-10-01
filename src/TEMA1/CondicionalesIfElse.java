package TEMA1;
import java.util.Scanner;
public class CondicionalesIfElse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1, num2; 
		
		boolean múltiplo; 
		
		Scanner teclado=new Scanner(System.in);//Scanner sirve para coger la información que introducimos por teclado
		
		
		System.out.println("Dime el primer número");//Le pido al usuario que introduzca el 1er numero
		
		num1=teclado.nextInt();//
		
		System.out.println("Dime el segundo número");//Le pido al usuario que introduzca el 2º numero
		
		num2=teclado.nextInt();
		
		múltiplo=((num1%num2==0)||(num2%num1==0)) && (num1!=0)&&(num2!=0); //&& es Y
		
		System.out.println(múltiplo);
		
		
	
		//Voy a imprimir si es verdad que uno de los nº es múltiplos del otro (Uno de los nº es múltiplo del otro) o si unos de los nº no es múltiplo del otro
		
		if(múltiplo) { //si toma el valor true ,Siempre que se usa if hay que abrir llave {
		System.out.println("Uno de los numeros es multiplo del tro");
		} else {	//si no toma el valor true
			System.out.println("Ninguno de los números es múltiplo del otro");
			 
		
		}
		teclado.close();
	}
	

}
