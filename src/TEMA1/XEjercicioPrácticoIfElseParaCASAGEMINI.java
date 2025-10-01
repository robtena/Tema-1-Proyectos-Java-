package TEMA1;	
import java.util.Scanner;

	public class XEjercicioPrácticoIfElseParaCASAGEMINI {

		public static void main(String[] args) {
			// TODO Auto-generated method stub

			/*EJERCICIO PARA EL LUNES 29 DE SEPTIEMBRE.
 
	Se organiza un viaje de finde curso y se quiere saber cuánto pagará cada alumno y cuánto se le tiene
	que pagar a la compañía. La forma de cobrar es la siguiente:

	-Si son 100 alumnos o más, el costo de cada alumno es de 65€
	 De 50 a 99 alumnos, el costo es de 70€
	 De 30 a 49 alumnos, el costo es de 95€
	 Menos de 30 alumnos, el costo de la renta del bus es de 4000€, sin importar el número de alumnos
	 El número de alumnos se introduce por teclado. Se muestra al final el precio total por consola*/
			
			Scanner sc=new Scanner (System.in);
			
			int numAlum;
		
			double precioAlum = 0; //Por no haberle asignado un valor no me dejaba ejecutar el programa
			double cobroEmp = 0; //Aquí me daba el mismo error que en el renglón anterior
			
			System.out.println("¿Cuántos alumnos acudirán al viaje de fin de curso?");
			
			numAlum=sc.nextInt();
			
			
			if (numAlum >= 100) {
				precioAlum = 65;
				cobroEmp = numAlum * precioAlum;
					
			}else if (numAlum<=99 && numAlum>=50) {
				precioAlum=70;
				cobroEmp=numAlum*precioAlum;
			
			}else if (numAlum<=49 && numAlum>=30) {
				precioAlum=90;
				cobroEmp=numAlum*precioAlum;
				
			}else if (numAlum<30) {
				precioAlum=4000/numAlum;
				cobroEmp=4000; //HASTA AQUÍ LLEGUÉ "SOLO"//
				
			} if (numAlum > 0) { //NO ENTIENDO ESTE IF
		
				System.out.println("------------------------------------"); //NO ENTIENDO
	            System.out.println("Para " + numAlum + " alumnos:");
	            // Usamos printf para formatear el dinero con 2 decimales y el símbolo €
	            System.out.printf("El precio a pagar por cada alumno es: %.2f€\n", precioAlum); //NO ENTIENDO
	            System.out.printf("A la empresa se le ha de pagar: %.2f€\n",cobroEmp); //NO ENTIENDO
			} else { //Este else cierra el if anterior
				System.out.println("El número de alumnos introducido no es válido.");
	        }
	        
	        sc.close(); // Buena práctica cerrar el Scanner al final
				
	        
	        /*AL FINAL ME TUVE QUE AYUDAR DE LA IA, MI CÓDIGO AL EJECUTAR EL PROGRAMA, 1º NO HACÍA NADA
	         *1º SE ME HABÍA OLVIDADO PONER UN SYSO PARA QUE ME PIDIERA EL Nº DE ALUMNOS POR TECLADO
	         *2º UNA VEZ INTRODUCÍA EL Nº NO ME DEVOLVÍA NINGÚN MENSAJE MÁS EN CONSOLA.
	         */
	        
				
				
				
				
			
		}
			
			}
			
			

