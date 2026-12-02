package condicionales;

import java.util.Scanner;

public class Aplicacion {
	
	public Aplicacion() {		
		Scanner s=new Scanner(System.in);
		
	/*	System.out.println("Introduce una edad:");
		int edad=s.nextInt();
		
		boolean esMayor=Condicionales.esMayorDeEdad(edad);
		System.out.println(esMayor);
	    Condicionales.comprobarEdad(edad);*/
		
		System.out.println("Introduce tu nota (entero):");
		int nota=s.nextInt();
		String calificacion=Condicionales.getCalificacion(nota);
		System.out.println(calificacion);
		
	}

	public static void main(String[] args) {
		Aplicacion a = new Aplicacion();
	}

}
