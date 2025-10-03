package Apuntes;

import java.util.Scanner;

public class SwitchYield {
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*El "switch" se usa cuando hay muchas condiciones, 
		y el "yield" guarda el valor de las variables pero no imprime en pantalla,
		SI HAY 2 LÍNEAS DE COMANDO EN CADA "case" HAY QUE USAR YIELD (Con sus llaves {..]
		SINO NO ES NECESARIO(si hay solo 1)		
		se usa el "default" para cerrar el condicional (como el else con el if),
		cuando todo lo anterior no es correcto y por último se usa
		un System.out.println();*/
		
		
		System.out.println("Escribeme un mes (1 al 12): ");
		Scanner sc = new Scanner(System.in);
		int mes = sc.nextInt();
		int dias = switch (mes) {
		case 1, 3, 5, 7, 8, 10, 12 -> 31; // -> Hace lo que hace "yield" pero solo con una línea (GUARDA EL VALOR Y FRENA LA EJECUCIÓN DEL SWITCH)
		case 2 -> 28;
		case 4, 6, 9, 11 -> 30;
		default -> { //Al haber 2 líneas de código tras default se necesita el uso del "yield")
			System.out.println("El mes es incorrecto");
			yield 0;
		
			
		}
		
		};
	
		System.out.println("El mes tiene: " + dias);

			
	}
	
	
}