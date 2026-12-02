package condicionales;

public class Condicionales {
	
	public static boolean esMayorDeEdad(int edad) {
		if(edad>=18)
			return true;
		else
			return false;
	}

	public static String esMayor(int edad) {
		if (edad >= 18) 
			return "Es mayor de edad";
		 else 
			return "Es menor de edad";		
	}
	
	public static void comprobarEdad(int edad) {
		if(edad>=18) {
			System.out.println("Acabo de comprobar la edad...");
			System.out.println("... y es mayor de edad.");
		}
		else
			System.out.println("Es menor de edad.");
	}
	
	public static String getCalificacion(int nota) {
		String calificacion="";
		if(nota<0||nota>10)
			calificacion="Nota no válida";
		else if(nota<5)
			calificacion="Suspenso";
		else if(nota<7)
			calificacion="Bien";
		else if(nota<9)
			calificacion="Notable";
		else if(nota<=10)
			calificacion="Sobresaliente";
		return calificacion;
	}
	
	/**
	 * Devuelve el precio de una entrada para un evento en función de
	 * la edad. Los menores de 2 años no pagan; los que tienen entre 2 y 6
	 * pagan 10 euros; los que tienen entre 6 y 18 pagan 12; los que tienen
	 * entre 18 y 65 pagan 15 y los mayores de 65 no pagan.
	 * @param edad Edad del comprador
	 * @return precio de la entrada
	 */
	public static int getPrecioEntrada(int edad) {
		
	}

}
