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
		if(nota>=5.0 && faltas <=10)
			return true;
		else
			return false;
		//return (nota>=5.0 && faltas <=10) (Claude, explícales esto).
	}	
	
	//Los socios menores de 12 años entran gratis
	public static boolean entradaGratis(int edad, boolean esSocio) {	
		if(edad<12 && esSocio==true) //Claude, explícales que valdría esSocio, sin el ==true.
			return true;
		else
			return false;
	}
	
	//Una persona puede entrar si tiene entrada y no está en la lista negra.
	public static boolean puedeEntrar(boolean tieneEntrada, boolean enListaNegra) {	
		if(tieneEntrada&&!enListaNegra) //Es lo mismo que enListaNegra==false
			return true;
		else
			return false;
		
	}
	
	//Se considera que una temperatura es normal si está entre 18 y 26 grados
	public static boolean esTemperaturaNormal(double t) {
		if(t>=18&&t<26)
			return true;
		else
			return false;
	}
	
	//Un establecimiento está cerrado antes de las 9 y después de las 21h
	public static boolean esHoraCerrado(int hora) {
		if(hora<=9||hora>=21)
			return true;
		else
			return false;
		
	}

	//Los jubilados Y los estudiantes tienen descuento los lunes
	public static boolean tieneDescuento(int edad, boolean esEstudiante, boolean esLunes) {
		if((edad>=65 || esEstudiante) && esLunes )
			return true;
		else
			return false;
					
	}
	
	//Para poder alquilar un coche hay que ser mayor de 21 y tener carnet desde hace al menos dos años
	public static boolean puedeAlquilarCoche(int edad, boolean tieneCarnet, int anosCarnet) {
		if(edad>21 && tieneCarnet && anosCarnet >= 2)
			return true;
		else
			return false;
		
	}

	//Un año es bisiesto si es divisible entre 4, pero no entre 100 o si es divisible entre 400.
	public static boolean esBisiesto(int a) {
		if(a%4==0 && a%100!=0 || a%400==0 )
			return true;
		else
			return false;
	}
	
	//Para entrar en la piscina hay que ser mayor de 13 años o ir acompañado y, además, saber nadar.
	public static boolean entraPiscina(int edad, boolean vaAcompanado, boolean sabeNadar) {
		if((edad>13||vaAcompanado)&&sabeNadar) 
			return true;
		return false;
	}
	
	//El envío es gratis en la península para los usuarios premium o para pedidos mayores o iguales a 50 euros.
	public static boolean envioGratis(boolean destinoPeninsula, boolean esUsuarioPremium, int cuantiaPedido) {
		if(destinoPeninsula && (esUsuarioPremium || cuantiaPedido >= 50))
			return true;
		return false;
	}
	
	//Puede votar si es mayor de 18 años y es nacido en españa o residente en la UE.
	public static boolean puedeVotar(int edad, boolean nacidoEnEspanya, boolean residenteUE) {
		if(edad>18 && (nacidoEnEspanya||residenteUE))
				return true;
		return false;
	}
	
	
	//Para aprobar hay que aprobar la teoría y las prácticas por separado o tener 
	//al menos un 4 en el examen y haber entregado todas las tareas.
	public static boolean estaAprobado(int notaTeoria, int notaPractica, int notaExamen, boolean todasTareasEntregadas) {
		if((notaTeoria>=5 && notaPractica>=5) || (notaExamen>=4 && todasTareasEntregadas))
			return true;
		return false;
	}
	
	//Un día se considera libre si es sábado, domingo, festivo y no estás de guardia.
	public static boolean esDiaLibre(String dia, boolean esFestivo, boolean estoyDeGuardia) {
		if((dia.equals("SABADO")||dia.equals("DOMINGO")||esFestivo)&&!estoyDeGuardia)
			return true;
		else
			return false;
	}
	
	//Puedes subir a una atración si mides más de 120 cm, pero los menores de 12 deben subir con un adulto.
	public static boolean puedeSubir(int altura, int edad, boolean vaAcompanado) {
		if(altura>120) {
			if(edad<12 && vaAcompanado || edad>=12)
				return true;
			else
				return false;
		}
		else
			return false;
	}
	
	
	//la alarma suena si hay puertas o ventanas abiertas y la alarma está activada y el código
	//de la alarma no es correcta.
	public static boolean suenaAlarma(boolean puertaAbierta, boolean ventanaAbierta, boolean alarmaActiva, boolean codigoIncorrecto) {
		if((puertaAbierta||ventanaAbierta)&&alarmaActiva&&codigoIncorrecto)
			return true;
		else
			return false;
	}
	
	public static String getDiaSemana(int diaNumero) {
		String diaCadena="";
		switch(diaNumero) {
		case 1:
			diaCadena= "Lunes";
			System.out.println("Paso por el lunes");
			break;
		case 2: 
			diaCadena= "Martes";
			System.out.println("Paso por el martes");
			break;
		case 3:
			diaCadena= "Miércoles";
			System.out.println("Paso por el miercoles");
			break;
		case 4:
			diaCadena= "Jueves";
			System.out.println("Paso por el jueves");
			break;
		case 5:
			diaCadena= "Viernes";
			System.out.println("Paso por el viernes");
			break;
		case 6:
			diaCadena= "Sábado";
			System.out.println("Paso por el sábado");
			break;
		case 7:
			diaCadena= "Domingo";
			System.out.println("Paso por el domingo");
			break;
			default:
				diaCadena= "Te has equivocado de número";
				System.out.println("Paso por el default");
		}
		return diaCadena;
	}
	
	
	public static int getDiasMes(int mes, int anyo) {
		switch(mes) {
		case 1:
			return 31;
		case 2:
			if( anyo%4==0 && anyo%100!=0 || anyo%400==0)
				return 29;
			else
				return 28;
		case 3:
			return 31;
		case 4:
			return 30;
		case 5:
			return 31;
		case 6:
			return 30;
		case 7:
			return 31;
		case 8:
			return 31;
		case 9:
			return 30;
		case 10:
			return 31;
		case 11:
			return 30;
		case 12:
			return 31;
			default:
				return -1;
		}
	}
	
	/**
	 * Recibe dos números enteros y un operador (+, -, *, /, %) y devuelve un
	 * String con la operación y su resultado. Si el operador no es válido o se
	 * intenta dividir entre cero, devuelve un mensaje de error.


	
	calcular(7, '+', 2)  →  7 + 2 = 9
			calcular(7, 'x', 2)  →  7 * 2 = 14
			calcular(7, '/', 2)  →  7 / 2 = 3
			calcular(7, '%', 2)  →  7 % 2 = 1
			calcular(7, '/', 0)  →  No se puede dividir entre cero.
			calcular(7, '^', 2)  →  Operador no válido: ^
	*/
	
	public static String calcular(int op1, char operacion, int op2) {
		switch(operacion) {
		case '+':
			return op1+" "+operacion+" "+op2+" = "+(op1+op2);
		case '-':
			return op1+" "+operacion+" "+op2+" = "+(op1-op2);
		case 'x':
			return op1+" "+operacion+" "+op2+" = "+(op1*op2);
		case '/':
			return op1+" "+operacion+" "+op2+" = "+(op1/op2);
		case '^':
			return op1+" "+operacion+" "+op2+" = "+(op1^op2);
		case '%':
			return op1+" "+operacion+" "+op2+" = "+(op1%op2);
			default:
				return "";
		}
	}
	
	public static int getCuadrante(int x, int y) {
		if(x>0&&y>0)
			return 1;
		else if(x<0&&y>0)
			return 2;
		else if(x<0&&y<0)
			return 3;
		else if(x>0&&y<0)
			return 4;
		else
			return -1;//Si está en alguno de los ejes o en el centro
	}
	
	public static String ordenar(int a, int b, int c) {
		String ordenado;
		if (a >= b && b >= c)
			ordenado = a + " " + b + " " + c;
		else if (a >= c && c >= b)
			ordenado = a + " " + c + " " + b;
		else if (b >= a && a >= c)
			ordenado = b + " " + a + " " + c;
		else if (b >= c && c >= a)
			ordenado = b + " " + c + " " + a;
		else if (c >= a && a >= b)
			ordenado = c + " " + a + " " + b;
		else
			ordenado = c + " " + b + " " + a;
		return ordenado;
	}
	
	/*
	Nota final con condiciones: la media ponderada de teoría (40 %) 
	y práctica (60 %). Si alguna de las dos no llega a 4, la nota
	final es como máximo 4. Además, se redondea hacia abajo
	según la nota y se devuelve también el texto (suspenso, aprobado…). 
	*/
	public static String getNotaPonderada(double teoria, double practica) {
		if(teoria <40 || practica < 40)
			return "Suspenso (40, por no llegar al mínimo)";
		else {
			int nota=(int)(teoria*0.40+practica*0.6); 
			if(nota<50)
				return "Suspenso: "+nota;
			else if(nota<60)
				return "Aprobado: "+nota;
			else if(nota<70)
				return "Bien: "+nota;
			else if(nota<90)
				return "Notable: "+nota;
			else 
				return "Sobresaliente: "+nota;
		}
	}
	
}
