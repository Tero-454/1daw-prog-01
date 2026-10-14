package unidad01.ejercicios;

import java.util.Scanner;

public class BoletinEjercicio004 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double total;
		System.out.println("Dime cuantos kg tienes: ");
		double kilos = sc.nextDouble();
		
		System.out.println("Dime cual es el precio inicial:");
		double precioInicial = sc.nextDouble();
		
		System.out.println("Dime que tipo de uva es (1 para A y 2 para B):");
		int tipo = sc.nextInt();
		
		System.out.println("Dime cual es el tamaño de la uva:");
		int tamano = sc.nextInt();
		if((tipo>0 && 2>= tipo)&&(tamano>0 && 2>= tamano))  {
			if(tipo ==	1 ) {
				if(tamano == 1) { total = kilos * (precioInicial + 0.20);
				System.out.printf("El preci total es de %.2f \n", total);
				}
				else { total = kilos * (precioInicial + 0.30);
				System.out.printf("El preci total es de %.2f \n", total);
				}
			}
			else {
				if(tamano ==1) {total = kilos * (precioInicial - 0.30);
				System.out.printf("El preci total es de %.2f \n", total);
				}
				else {total = kilos * (precioInicial - 0.50);
				System.out.printf("El preci total es de %.2f \n", total);}
			}
		}
		else {
			System.out.println("Los valores introducidos no son correctos");
		}	
	}	
}
