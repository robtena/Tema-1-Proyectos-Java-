package Apuntes;

import java.util.Scanner;
 
public class Ejercicio1SwitchSinYield {

	
	public static void main(String[] args) {
		
/* El ejemplo anterior se hizo con yield cuando no era necesario porque solo
teniamos una línea de instrucción, solo es necesario yield cuando hay más
de una línea de instrucción utilizando -> y {} 
->: La función que tiene es parar de ejecutar switch y guarda el valor, pero
cuando hay más de una línea solo para de el ejecutar el switch ya que el 
valor lo guarda el yield*/
		
	Scanner sc = new Scanner(System.in);
		System.out.println("Dime tu nota");
		int nota = sc.nextInt();
		String result = switch (nota) {
		case 0,1,2,3,4 -> "Insuficiente";
	
		case 5 ->  "Suficiente";
		
		case 6-> "bien";
		
		case 7,8-> "notable";
		
		case 9,10 -> "sobresaliente";
		
		default -> 
		  "La nota no es correcta";
		};
		System.out.println(result);

	}

}