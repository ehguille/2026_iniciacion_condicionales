package condicionales;

import java.util.Scanner;

public class Aplicacion {
	
	public Aplicacion() {		
		Scanner s=new Scanner(System.in);
		
	/*	System.out.println("Introduce una edad:");
		int edad=s.nextInt();
		
		boolean esMayor=Condicionales.esMayorDeEdad(edad);
		System.out.println(esMayor);
	    Condicionales.comprobarEdad(edad);
		
		System.out.println("Introduce tu nota (entero):");
		int nota=s.nextInt();
		String calificacion=Condicionales.getCalificacion(nota);
		System.out.println(calificacion);
		
		System.out.println("Introduce tu edad:");
		int edad=s.nextInt();
		int precio=Condicionales.getPrecioEntrada(edad);
		System.out.println("Precio="+precio);*/
		System.out.println("Introduce un número para saber si es par:");
		int numero=s.nextInt();
		boolean resultado=Condicionales.esPar(numero);
		System.out.println(resultado);
		
	}

	public static void main(String[] args) {
		Aplicacion a = new Aplicacion();
	}

}
