package ejerciciosExpresiones;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		/*
		 * 	Realiza un programa que nos pida cuantos segundos duró un concierto,
			y nos calcule cuantas horas, minutos y segundos son.
		 */
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("¿Cuantos segundas duro el concierto?: ");
		int totalSegundos = sc.nextInt();
		
		int horas = totalSegundos / 3600;
		int minutos = (totalSegundos % 3600) /60;
		int segundos = totalSegundos % 60;
		
		System.out.println("El concierto duro: " + horas + "h" + minutos + "m" + segundos + "s");
		
		
		
		
		sc.close();

	}

}
