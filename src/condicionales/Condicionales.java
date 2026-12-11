package condicionales;

public class Condicionales {

	public static boolean esMayorDeEdad(int edad) {
		if (edad >= 18)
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
		if (edad >= 18) {
			System.out.println("Acabo de comprobar la edad...");
			System.out.println("... y es mayor de edad.");
		} else
			System.out.println("Es menor de edad.");
	}

	public static String getCalificacion(int nota) {
		String calificacion = "";
		if (nota < 0 || nota > 10)
			calificacion = "Nota no válida";
		else if (nota < 5)
			calificacion = "Suspenso";
		else if (nota < 7)
			calificacion = "Bien";
		else if (nota < 9)
			calificacion = "Notable";
		else if (nota <= 10)
			calificacion = "Sobresaliente";
		return calificacion;
	}

	/**
	 * Devuelve el precio de una entrada para un evento en función de la edad.
	 * 
	 * Primera opción: los que tienen entre 2 y 6 pagan 10 euros; los que tienen
	 * entre 6 y 18 pagan 12; los que tienen entre 18 y 65 pagan 15 y los mayores de
	 * 65 no pagan.
	 * 
	 * Segunda opción: Los menores de 2 años no pagan; Los menores de 7 pagan 10;
	 * Los menores de 18 pagan 12; Los mayores de 64 no pagan. Todos los demás
	 * (entre 18 y 65) pagan 15.
	 * 
	 * @param edad Edad del comprador
	 * @return precio de la entrada
	 */
	public static int getPrecioEntrada(int edad) {
		/*
		 * primera opción if(edad<2) return 0; else if(edad>=2&&edad<6) return 10; else
		 * if(edad>=6&&edad<18) return 12; else if(edad>=18&&edad<65) return 15; else
		 * return 0; //segunda opción if(edad<2) return 0; else if(edad<7) return 10;
		 * else if(edad<18) return 12; else if(edad>64) return 0; else return 15;
		 * //tercera opción MAL if(edad<2) return 0; else if(edad<18) return 10; else
		 * if(edad<18) return 12; else if(edad>64) return 0; else return 15;
		 */
		// cuarta opción (no considera edades negativas)
		if (edad < 2 || edad >= 65)
			return 0;
		else if (edad >= 2 && edad < 6)
			return 10;
		else if (edad >= 6 && edad < 18)
			return 12;
		else
			return 15;
	}

	/**
	 * Método que recibe una temperatura en grados centígrados y devuelve un String
	 * diciendo que si hay menos de 0 grados hace frío, si hace más de 0 grados hace
	 * calor, y si hace 0 grados no hace ni frio ni calor.
	 */
	public static String evaluarTemperatura(int grados) {
		/*
		 * Primera versión: funciona. String temperatura=""; if(grados<0)
		 * temperatura="Hace frío."; else if(grados>0) temperatura="Hace calor."; else
		 * if(grados==0) temperatura="Ni frío ni calor."; else
		 * temperatura="Esto no va a pasar nunca"; return temperatura;
		 */
		/* Segunda versión */
		if (grados < 0)
			return "Hace frío.";
		else if (grados > 0)
			return "Hace calor";
		else
			return "Ni frío ni calor.";
	}

	/**
	 * Método que recibe un número entero y un booleano que es true si el número es
	 * par
	 */
	public static boolean esPar(int numero) {
		/*if (numero % 2 == 0)
			return true;
		else
			return false;
		*/
		return numero%2==0;
	}

	/**
	 * Método que recibe un número entero y muestra un mensaje según sea múltiplo de
	 * 3, de 5, de ambos o de ninguno.
	 */
	public static void multiploDeTresOCinco(int numero) {
		if (numero % 3 == 0 && numero % 5 == 0)
			System.out.println("Es múltiplo de 3 y 5.");
		else if (numero % 3 == 0)
			System.out.println("Es múltiplo de 3.");
		else if (numero % 5 == 0)
			System.out.println("Es múltiplo de 5.");
		else
			System.out.println("Ni por 3 ni por 5.");
	}

	public static int mayorDeDos(int a, int b) {
		if (a > b)
			return a;
		return b;
	}

	public static boolean puedeConducir(int edad, boolean tieneCarnet) {
		if( edad>=18 && tieneCarnet==true)
			return true;
		else 
			return false;
	}
	
	public static boolean puedeConducirAlternativo(int edad, boolean tieneCarnet) {
	/*	if(edad<18||!tieneCarnet)
			return false;
		else
			return true;*/
		return !(edad<18||!tieneCarnet);
	}
	
	public static String mensajeConducir(int edad, boolean tieneCarnet) {
		if (puedeConducir(edad, tieneCarnet))
			return "Puedes conducir";
		else if (edad < 18)
			return "Aún eres menor";
		else
			return "Necesitas sacarte el carnet";
	}
	
	//Aprueba si la nota es mayor o igual que cinco y tiene 10 faltas o menos
	public static boolean apruebaAsignatura(double nota, int faltas) {	
	
	//Los socios menores de 12 años entran gratis
	public static boolean entradaGratis(int edad, boolean esSocio) {	}
	
	//Una persona puede entrar si tiene entrada y no está en la lista negra.
	public static boolean puedeEntrar(boolean tieneEntrada, boolean enListaNegra) {	}
	
	//Se considera que una temperatura es normal si está entre 18 y 26 grados
	public static boolean esTemperaturaNormal(double t) {		}
	
	//Un establecimiento está cerrado antes de las 9 y después de las 21h
	public static boolean esHoraCerrado(int hora) {}

	//Los jubilados Y los estudiantes tienen descuento los lunes
	public static boolean tieneDescuento(int edad, boolean esEstudiante, boolean esLunes) {	}
	
	//Para poder alquilar un coche hay que ser mayor de 21 y tener carnet desde hace al menos años
	public static boolean puedeAlquilarCoche(int edad, boolean tieneCarnet, int anosCarnet) {}

	//Un año es bisiesto si es divisible entre 4, pero no entre 100 y si es divisible entre 400.
	public static boolean esBisiesto(int a) {}
	
}
