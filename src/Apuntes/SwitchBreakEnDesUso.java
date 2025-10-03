package Apuntes;

import java.util.Scanner;

public class SwitchBreakEnDesUso {
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*EL BREAK ES UN COMANDO EN DESUSO DESDE JAVA14*/
		
		        System.out.println("Escríbeme un mes (1 al 12): ");
		        Scanner sc = new Scanner(System.in);
		        int mes = sc.nextInt();

		        // 1. La variable 'dias' se declara ANTES del switch
		        int dias = 0; 

		        // Este switch ejecuta acciones, no devuelve un valor
		        switch (mes) {
		            // 2. Agrupamos los casos que tienen el mismo resultado
		            case 1:
		            case 3:
		            case 5:
		            case 7:
		            case 8:
		            case 10:
		            case 12:
		                dias = 31; // 3. Asignamos el valor a la variable
		                break;     // 4. Salimos del switch con break

		            case 4:
		            case 6:
		            case 9:
		            case 11:
		                dias = 30;
		                break;

		            case 2:
		                System.out.println("¿Es año bisiesto? (s/n)");
		                char esBisiesto = sc.next().charAt(0);
		                if (esBisiesto == 's') {
		                    dias = 29;
		                } else {
		                    dias = 28;
		                }
		                break;

		            default:
		                System.out.println("El mes es incorrecto.");
		                // 'dias' se queda en 0, que es su valor inicial
		                break;
		        }

		        // El resto del código es igual
		        if (dias != 0) {
		            System.out.println("Ese mes tiene " + dias + " días.");
		        }
		    }
		}