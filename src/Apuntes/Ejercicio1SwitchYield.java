package Apuntes;

import java.util.Scanner;

public class Ejercicio1SwitchYield {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

				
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
				case 0,1,2,3,4 -> {
					System.out.println("La nota es: "); 
					yield "Insuficiente"; /*Aquí se usa "yield en cada línea de código porque se escribe + de 1 línea de instrucción*/
				}
			    case 5 -> {
					System.out.println("La nota es: ");
					yield "Suficiente"; /*Aquí se usa "yield en cada línea de código porque se escribe + de 1 línea de instrucción*/
				}
				case 6 -> {
					System.out.println("La nota es: ");
					yield "bien"; /*Aquí se usa "yield en cada línea de código porque se escribe + de 1 línea de instrucción*/
				}
				case 7,8 -> {
					System.out.println("La nota es: ");
					yield "notable"; /*Aquí se usa "yield en cada línea de código porque se escribe + de 1 línea de instrucción*/
				}
				case 9,10 -> {
					System.out.println("La nota es: ");
					yield "sobresaliente"; /*Aquí se usa "yield en cada línea de código porque se escribe + de 1 línea de instrucción*/
				}
				default -> {
					yield "La nota no es correcta"; /*Aquí se usa "yield en cada línea de código porque se escribe + de 1 línea de instrucción*/
				}
				
				};
		      System.out.println(result);

			}

		
		
	}

