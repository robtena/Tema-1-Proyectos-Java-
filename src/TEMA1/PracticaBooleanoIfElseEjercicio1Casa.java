package TEMA1;

public class PracticaBooleanoIfElseEjercicio1Casa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*Ejercicio 1: El Gerente Cauteloso
		Imagina que eres el gerente de tu antigua tienda y quieres decidir si un cliente puede comprar un casco.
		La regla es simple: solo puede comprar si tiene dinero y si el casco está en stock.*/
		 
		boolean tieneDinero=true;
		boolean cascoEnStock=false;
		if (tieneDinero && cascoEnStock) {
			// Este código se ejecutará si la condición es verdadera
			System.out.println("El cliente puede comprar el casco");
		} else {
			
		}
            // Este código se ejecutará si la condición es falsa
            System.out.println("El cliente no puede comprar el casco.");
            
        /*Supongamos ahora que tanto el boolean tieneDinero=true como el boolean cascoEnStock=true
         * el resultado que nos devolverá será que el cliente puede comprar el casco tienedinero+haystock   
         */
            tieneDinero = true;
    		cascoEnStock = true;
    		if (tieneDinero && cascoEnStock) {
    			// Este código se ejecutará si la condición es verdadera
    			System.out.println("El cliente puede comprar el casco");
    		} else {
                // Este código se ejecutará si la condición es falsa
                System.out.println("El cliente no puede comprar el casco.");



        }
    }


		
		



	}

