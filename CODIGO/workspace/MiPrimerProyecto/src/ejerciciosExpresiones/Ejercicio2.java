package ejerciciosExpresiones;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		/*
		 * Diseña un programa que indique si un número pasado por teclado es
		 * múltiplo de siete o no.
		 */
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Teclea un numero: ");
		int numero = sc.nextInt();
		
		boolean resultado = (numero % 7 == 0);
		System.out.println("¿Es multiplo de 7?: " + resultado);
		
		

	}

}
