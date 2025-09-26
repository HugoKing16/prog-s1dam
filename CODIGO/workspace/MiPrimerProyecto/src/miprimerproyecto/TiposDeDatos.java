package miprimerproyecto;

public class TiposDeDatos {

	public static void main(String[] args) {
		// Vamos a probar los tipos de datos boolean
		
		boolean hayColor;
		
		hayColor = true;
		hayColor = false;
		
		//tipos caracter
		String frase; //variable donde guardar un texto largo 
		char letra; //variable donde solo cabe una letra
		
		frase = "Hola a todos";
		letra = 'a';
		letra = '\t'; //caracter tabulador
		letra = '\n'; //caracter intro
		
		frase = "Hola\na todos";
		
		System.out.println(frase);
		
		//tipos numericos enteros 
		
		byte pequeña;
		short mediana;
		int grande;
		long enorme;
		
		pequeña = 16;
		mediana = 20000;
		grande = 1821414;
		enorme = 18488795648L;
		
		float pocosDecimales;
		double muchosDecimales;
		
		pocosDecimales = 1773323323.323223F;
		muchosDecimales = 2343434334343.34343434;
		
		pequeña --;
		pequeña = (byte)(pequeña - 1);
		System.out.println(pequeña);
		
		boolean resultado;
		
		resultado = mediana > grande;
		
		System.out.println(resultado);
		
		//probar los operadores logicos
		boolean hayToner = true;
		boolean hayPapel = false;
		
		resultado = hayToner && hayPapel;
		
		System.out.println("Puedo imprimir?: " + resultado );
		
		boolean familiaNumerosa = false;
		boolean rentaFamiliarBaja = true;
		
		resultado = familiaNumerosa || rentaFamiliarBaja;
		
		System.out.println("¿Me darán beca?" + resultado);
		
		
		
	}

	
}
