package ejerciciosExpresiones;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		/*
		 * 	Realiza un programa que cuando un cliente de un banco quiere sacar
			una cantidad de dinero de su cuenta, calcule cuantos billetes tenemos
			que darle. Siempre calcularemos la mínima cantidad de billetes.
			Teclea la cantidad de euros: 3475
			La cantidad de billetes que te tengo que dar es:
			6 billetes de 500€
			2 billetes de 200€
			0 billetes de 100€
			1 billetes de 50€
			1 billetes de 20€
			0 billetes de 10€
			1 billetes de 5€
		 */

		Scanner sc = new Scanner(System.in);
		
		System.out.print("Teclea la cantidad de euros: ");
		int cantidad = sc.nextInt();
		
		int[] billetes = {500,200,100,50,20,10,5};
		
		System.out.println("La cantidad de billetes que tengo que dar es: ");
		
		for(int billete : billetes) {
			int numBilletes = cantidad / billete;
			cantidad %= billete;
			System.out.println(numBilletes + " billetes de "+ billete + "$");
		}
		
		
		
		
		sc.close();
		
	}

}
