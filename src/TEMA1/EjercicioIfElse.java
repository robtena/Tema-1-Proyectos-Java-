package TEMA1;
import java.util.Scanner;
public class EjercicioIfElse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		//Se le va a pedir al usuario un nº entero y tenemos que decir cuantas cifras tiene (Ej:El nº tiene una cifra...//
		
		Scanner sc=new Scanner (System.in) ;//Aquí sustituimos teclado por sc(scan)
		
		System.out.println("Introduce un número entero");
		int num=sc.nextInt();
		
		if(num>=10 && num<10) {	//if(condiciones) {instrucciones}else{instrucciones}
			System.out.println("El número tiene 1 cifra");
		}else if(num>=10 && num<=100) { //else if se usa para decir NO es el anterior pero te digo nuevas condiciones
			System.out.println("El número tiene 2 cifras");
		}else if(num>=100 && num<=1000) {
			System.out.println("El número tiene 3 cifras");
		}else if(num>=1000 && num<=10000) {
			System.out.println("El número tiene 4 cifras");
		}else if(num>=10000 && num<=100000) {
			System.out.println("El número tiene 5 cifras");
		}else {
			System.out.println("El número tiene más de 5 cifras");
			
		
		}
		sc.close();
		

	}	
}




