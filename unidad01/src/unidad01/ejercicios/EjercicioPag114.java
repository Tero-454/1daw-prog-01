package unidad01.ejercicios;

import java.util.Scanner;

public class EjercicioPag114 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime un numero");
		int numero = sc.nextInt();
		int aux = numero;
		if(numero >= 0 && numero < 10) {
		System.out.printf("El %d es CAPICÚA \n", aux);
		}
		else if(numero < 100) {
			int unidades = numero %10;
			int decenas = numero /10;
			if (unidades == decenas) {
				System.out.printf("El %d es CAPICÚA \n", aux);
			}
			else {
					System.out.printf("El %d NO es CAPICÚA \n", aux);
				}
		}
		else if(numero < 1000) {
			 int unidades = numero % 10;
			 numero = numero / 10;
			 int decenas = numero % 10; 
			 numero = numero /10;
			 int centenas = numero % 10;
			 if (unidades == centenas) {
				 System.out.printf("El %d es CAPICÚA \n", aux);
			 }
			 else {System.out.printf("El %d NO es CAPICÚA \n", aux);}
		}	 
		else if(numero < 10000 && numero > 1000) {
			int unidades = numero % 10;
			numero = numero / 10;
			int decenas = numero % 10; 
			numero = numero /10;
			int centenas = numero % 10;
			numero = numero /10;
			int millares = numero % 10;
			if (unidades == millares && decenas == centenas) {
				System.out.printf("El %d es CAPICÚA \n", aux);
			 }
			else {System.out.printf("El %d NO es CAPICÚA \n", aux);}
			}
	}
			
}


