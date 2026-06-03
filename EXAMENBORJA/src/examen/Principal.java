package examen;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Buenos días Ceinmark, soy Marta Gómez");
        System.out.print("Introduce un número para averiguar si es primo o no: ");
        int numero = teclado.nextInt();
        
        int contadorDivisores = 0;
        String divisores = "";
        
        // Algoritmo para calcular divisores
        for (int i = 1; i <= numero; i++) {
            if (numero % i == 0) {
                contadorDivisores++;
                if (divisores.equals("")) {
                    divisores += i;
                } else {
                    divisores += ", " + i;
                }
            }
        }
        
        // Verificar si es primo
        if (contadorDivisores == 2) {
            System.out.println("El " + numero + " es primo");
        } else {
            System.out.println("El " + numero + " no es primo");
        }
        
        System.out.println("Los divisores del " + numero + " son: " + divisores);
        
     }
}