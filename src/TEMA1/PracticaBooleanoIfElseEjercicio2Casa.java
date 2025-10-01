package TEMA1;

public class PracticaBooleanoIfElseEjercicio2Casa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*Ejercicio 2: El Reponedor Precavido:
		Eres el encargado de reponer las existencias. Hay un producto, unos guantes,
		 que se compran solo si el precio de compra no es muy alto y además hay poca cantidad en el almacén.*/
		 
		boolean precioEsAlto=false;
		boolean hayPocoStock=true;
		if (!precioEsAlto&&hayPocoStock) { /*MPORTANTE ==> En Java, el signo de exclamación ! es el operador de negación lógica.
		 Su función es invertir el valor de verdad de una expresión booleana, es decir, cambia un true por un false y un false por un true.*/
			System.out.println("Hay que pedir más guantes!");
		} else {
			System.out.println("El stock está bien, no hace falta pedir.");
		}
		
		/*Aquí veremos que pasa si cambiamos la condición de precioEsAlto a false*/
		//El resultado será que obtendremos el texto Hay que pedir más guantes por consola ya que si(if) (precioEsAlto
		
		precioEsAlto=true;
		hayPocoStock=true;
		if (!precioEsAlto&&hayPocoStock) {
			System.out.println("Hay que pedir más guantes!");
		} else {
			System.out.println("El stock está bien, no hace falta pedir.");
			
			
			
		/*Ejercicio 3: El Asesor Sincero
		Un cliente te pregunta si una chaqueta de piel es impermeable. Tú sabes que las de piel, por lo general, no lo son.
		Además, sabes que hay que advertir al cliente que no la use para la lluvia, y si no es impermeable
		habrá que recomendarle una chaqueta de cordura que sí lo sea.*/

		boolean esImpermeable=false;
		if(esImpermeable) {
			System.out.println("La chaqueta es impermeable");
		} else { 
			System.out.println("Te recomiendo otra de cordura");
	}

		}
		}
}
