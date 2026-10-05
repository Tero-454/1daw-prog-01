package unidad01.ejercicios;

import java.util.Scanner;

public class Ejercicio004 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime las correctas: ");
		int correctas = sc.nextInt(); 
		System.out.println("Dime las incorrectas: ");
		int incorrectas = sc.nextInt();
		System.out.println("Dime las que haz dejado en balanco: ");
		int blanco = sc.nextInt(); 
		int notaTotal = correctas * 5 - incorrectas;
		int preguntasTotal = 5*(correctas + incorrectas + blanco);
		System.out.printf("Tu nota total es %d/%d\n", notaTotal, preguntasTotal);
		
	}

}
