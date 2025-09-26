package miprimerproyecto;

import sun.nio.cs.ext.MSISO2022JP;

public class EjerciciosOperadores {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x;
		int y;
		int z;
		final float PI=3.141592F;
		final float E=2.718281F;
		x=1;
		y=4;
		z=10;
		
		System.out.println(2 * x + 0.5 * y - 1 / 5 * z);
		//si poner 5.0 usa decimales si son numeros enteros,tambien le puedes poner una F ej 5F tipo float, tambien le puedes poner la D de doble
		
		System.out.println(PI * x * x > y || 2 * PI * x <= z);
		//PI * 1 * 1 > 4 || 2 * PI * 1 <= 10
		
		System.out.println(x - y + z + PI - E + 2.576689);
		//1 - 4 + 10 + PI - E + 2.576689
		
		System.out.println(- 3 * x + 2 * y - 1 / 2 * z);
		//- 3 * 1 + 2 * 4 - 1 /2 * 10 

		System.out.println(x > 3 && y == 4 || x + y <= z);
		//1 > 3 && 10 == 4 || 1 + 4 <= 10 
		
		System.out.println(x > 3 &&( y == 4 || x + y <= z));
		//1 > 3 && (10 == 4 || 1 + 4 <= 10)
		
		System.out.println(! ( 2 * x == y / 2 || ( PI - E ) * z > y ));
		//(! (2 * 1 == 4 / 2 || (3.141592 - 2.718281) * 10> 4 ) "!"= Cambia el signo si es true y hay esto "!" cambia a false e igual al reves 
		
		System.out.println(! ( 2 * x == y / 2 || ( PI - E ) * z> y ) ==( ! (y / 2 == 2 * x) && !( y <( PI - E ) * z)));
		//(! (2 * 1 == 4 / 2 || (3.141592 - 2.718281) * 10> 4 ) ==( ! (4 / 2 == 2 * 1) && !(4 <(3.141592 -  2.718281) * 10)))
		
		
		int resultado = 5 * (int)Math.pow(x, -2) + 3 * x - 6;
		System.out.println("Resultado del ejercicio 1: " + (resultado >= 0));
		//double resultado = 5 * Math.pow(x, -2) + 3 * x - 6;
		
		//Evaluar expresion 2
		
		System.out.println("Resultado del ejercicio 2: " + ((x + y) / x + (z-y) / y > y / x ));
		
		//Ejercicio 3
		
		System.out.println("Resultado del ejercicio 3: " + (x + y <= z && z< y + z ) );
		
		//4. Comprobar que x es igual a y, pero no es igual a z.
		
		System.out.println("Resultado del ejercicio 4: " + (x == y && x != z));
		
		/*6. Dado un día(da), mes(ma) y año(aa) actuales y el día(dn), mes(mn) y año(an) de
		nacimiento de una persona, crea una expresión que compruebe si hoy cumple 20
		años.
		 */
		
		int aa=2025 , ma=9 , da=24;
		int an=2005 , mn=9 , dn=24;
		
		boolean cumple =  aa-an==20 && ma == mn && da == dn;
		System.out.println("Hoy es tu 20 cumpleaños: " + cumple);
		
		//8. Obtener el resultado de ejecución del siguiente código:
		
		int x;
		int y=3;
		int z=6;
		
		System.out.println(x = z - y++);
		
		x += y--;
		z = y + (--x);
		
		
	}

}