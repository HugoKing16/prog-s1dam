package ejerciciosExpresiones;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		/*
		 * 	Elabora un programa que nos pregunte nuestro peso, y calcule cuanto
			pesaríamos si nos vamos a vivir a la Luna. Sabemos que en la Tierra la
			gravedad en de 9.8, mientras que en la Luna es de 1.62
		 */

		 Scanner sc = new Scanner(System.in);
		 //declaro dos constantes para las direntes gravedades
		 final double GTIERRA = 9.8;
	     final double GLUNA = 1.62;
		 
	     
		 System.out.print("Introduce tu peso en la tierra (KG): ");
		 double pesoTierra = sc.nextDouble();
		 
		 double respuesta = pesoTierra * GLUNA / GTIERRA;
		 System.out.println("Tu peso en la luna seria de "+ respuesta + "KG");
		 
		 
		 sc.close();
	}

}
