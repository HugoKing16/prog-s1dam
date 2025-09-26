package miprimerproyecto;

public class Pruebas {

    public static void main(String[] args) {
        // Boolean
        boolean hayColor = true;
        System.out.println("¿Hay color? " + hayColor);

        // Char y String
        char letra = 'a';
        String frase = "Hola a todos";
        System.out.println("Letra: " + letra);
        System.out.println("Frase: " + frase);

        // Caracteres especiales en String
        frase = "Hola\na todos"; // salto de línea
        System.out.println("Frase con salto de línea:\n" + frase);

        // Numéricos enteros
        byte numeroByte = 16;
        short numeroShort = 20000;
        int numeroInt = 1_821_414;
        long numeroLong = 18_488_795_648L;

        // Numéricos decimales
        float numeroFloat = 1_773.323F;
        double numeroDouble = 2_343_434_334_343.34343434;

        // Mostrar valores
        System.out.println("byte: " + numeroByte);
        System.out.println("short: " + numeroShort);
        System.out.println("int: " + numeroInt);
        System.out.println("long: " + numeroLong);
        System.out.println("float: " + numeroFloat);
        System.out.println("double: " + numeroDouble);

        // Operadores aritméticos y 'casting'
        numeroByte--; // decremento 1
        numeroByte = (byte) (numeroByte - 1); // otro decremento con 'casting' explícito
        System.out.println("byte tras decrementos: " + numeroByte);

        // Comparaciones
        boolean resultado = numeroShort > numeroInt;
        System.out.println("¿short > int? " + resultado);

        // Operadores lógicos
        boolean hayToner = true;
        boolean hayPapel = false;

        boolean puedoImprimir = hayToner && hayPapel; // AND
        System.out.println("¿Puedo imprimir? " + puedoImprimir);

        boolean familiaNumerosa = false;
        boolean rentaFamiliarBaja = true;

        boolean beca = familiaNumerosa || rentaFamiliarBaja; // OR
        System.out.println("¿Me darán beca? " + beca);

        // Negación y XOR (solo uno de los dos es verdadero)
        System.out.println("¿No hay papel? " + !hayPapel);
        boolean exactamenteUno = hayToner ^ hayPapel; // XOR
        System.out.println("¿Hay exactamente uno de los dos (tóner o papel)? " + exactamenteUno);
    }
}
