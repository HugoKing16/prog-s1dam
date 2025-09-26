package ejerciciosExpresiones;

import java.util.Scanner;

public class Ejercicio7 {

	public static void main(String[] args) {
		/*
		 * 	Prepara un programa que pide por teclado tres números y nos dice si
			están ordenados o no.
		 */
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Introduce el primer numero: ");
		int a = sc.nextInt();
		
		System.out.println("Introduce el segundo numero: ");
		int b = sc.nextInt();
		
		System.out.println("Introduce el tercer numero: ");
		int c = sc.nextInt();
		
		boolean ascendente = (a <= b && b <= c);
	    boolean descendente = (a >= b && b >= c);

	    System.out.println("¿Ascendente? " + ascendente);
	    System.out.println("¿Descendente? " + descendente);

		
		sc.close();
	}

}
