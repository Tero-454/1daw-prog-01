package unidad01.ejercicios;

import java.util.Scanner;

public class Ejercicio017 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime un número de 2 cifras: ");
		int numero = sc.nextInt();
		
		int unidades = numero % 10;
		int decenas = numero / 10;
		int invertido = unidades * 10 + decenas;
		System.out.println("El numero invertido es "+invertido);

	}

}
