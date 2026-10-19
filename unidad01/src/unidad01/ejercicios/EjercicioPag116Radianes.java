package unidad01.ejercicios;

import java.util.Scanner;

public class EjercicioPag116Radianes {
	public static void main(String[]args) { 
	Scanner sc = new Scanner(System.in);
	System.out.println("Dime los grados que tiene el angulo: ");
	int grados = sc.nextInt();
	int aux = grados;
	grados = grados %360;
	double radianes = grados * Math.PI / 180;
	
	System.out.printf("El ángulo %d equivale a %.3f radianes \n", aux, radianes);

	}
}
