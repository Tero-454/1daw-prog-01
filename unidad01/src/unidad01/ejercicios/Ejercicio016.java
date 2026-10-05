package unidad01.ejercicios;

import java.util.Scanner;

public class Ejercicio016 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime la hora de salida: ");
		int hSalida =sc.nextInt();
		System.out.println("Dime la minutos de salida: ");
		int mSalida =sc.nextInt();
		System.out.println("Dime la segundos de salida: ");
		int sSalida =sc.nextInt();
		System.out.println("Dime los segundos que tardas en salir: ");
		int segundos =sc.nextInt();
		int sTotales = hSalida * 3600 + mSalida + 60 + sSalida + segundos;
        int horas = (sTotales/3600)%24;
        int minutos = (sTotales %3600)/60;
        int segundosRestantes = (sTotales %3600)%60;
        System.out.printf("Llegas en %d:%d:%d\n",horas , minutos , segundosRestantes);
	
	}
}
