package condicionales;

import java.util.Scanner;

public class Aplicacion {

	public Aplicacion() {
		Scanner s = new Scanner(System.in);

		/*
		 * System.out.println("Introduce una edad:"); int edad=s.nextInt();
		 * 
		 * boolean esMayor=Condicionales.esMayorDeEdad(edad);
		 * System.out.println(esMayor); Condicionales.comprobarEdad(edad);
		 * 
		 * System.out.println("Introduce tu nota (entero):"); int nota=s.nextInt();
		 * String calificacion=Condicionales.getCalificacion(nota);
		 * System.out.println(calificacion);
		 * 
		 * System.out.println("Introduce tu edad:"); int edad=s.nextInt(); int
		 * precio=Condicionales.getPrecioEntrada(edad);
		 * System.out.println("Precio="+precio);
		 * System.out.println("Introduce un número para saber si es par:"); int
		 * numero=s.nextInt(); boolean resultado=Condicionales.esPar(numero);
		 * System.out.println(resultado); Condicionales.multiploDeTresOCinco(1);
		 * Condicionales.multiploDeTresOCinco(9);
		 * Condicionales.multiploDeTresOCinco(10);
		 * Condicionales.multiploDeTresOCinco(15);
	
		System.out.println("Introduce dos números:");
		int mayor = Condicionales.mayorDeDos(s.nextInt(), s.nextInt());
		System.out.println("El mayor es: " + mayor);

		System.out.println(Condicionales.mensajeConducir(20, true));
		System.out.println(Condicionales.mensajeConducir(16, true));
		System.out.println(Condicionales.mensajeConducir(30, false));
¡
		boolean puedeConducir;
		int edad=23;
		boolean tieneCarnet=true;
		puedeConducir=Condicionales.puedeConducir(edad, tieneCarnet);
		System.out.println(edad+ "&&" + tieneCarnet+"="+puedeConducir);

		int edad=70;
		boolean esEstudiante=true;
		boolean esLunes=false;
		
		boolean resultado=Condicionales.tieneDescuento(edad, esEstudiante, esLunes);
		
		System.out.println("edad="+edad+";esEstudiante="+esEstudiante+";esLunes="+esLunes+";resultado="+resultado);
		
		s.close();
		
		String dia="LUNES";
		String dia2="LUNES";
		
		if(dia.equals(dia2))
			System.out.println("Son iguales");
		else
			System.out.println("Son distintos");
		
		String dia=Condicionales.getDiaSemana(6);
		System.out.println(dia);
		System.out.println(Condicionales.calcular(1, '+', 2));
		System.out.println(Condicionales.getNotaPonderada(55, 100));*/
	}

	public static void main(String[] args) {
		Aplicacion a = new Aplicacion();
	}

}
