package unidad01.ejercicios;

import java.util.Scanner;

public class BoletinEjercicio003 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime ha que dia estamos");
		int dia = sc.nextInt();
		System.out.println("Dime ha que mes estamos");
		int mes = sc.nextInt();
		System.out.println("Dime en que año estamos");
		int anyo = sc.nextInt();
		
		switch(mes) {
		case 1,3,5,7,8,10,12:{
			if(31 >= dia && dia > 0) {System.out.printf("La fecha %d/%d/%d es correcta \n", dia, mes, anyo);}
			else {System.out.println("La fecha no es correcta");}
		}
		break;
		case 4,6,9,11:{
			if(30 >= dia && dia > 0) {System.out.printf("La fecha %d/%d/%d es correcta \n", dia, mes, anyo);}
			else {System.out.println("La fecha no es correcta");}
		}
		break;
		case 2:{
			if ((0 == anyo % 4 && anyo % 100 != 0)||(anyo % 400 == 0)) {
						if (29 >= dia && dia > 0) {
								System.out.printf("La fecha %d/%d/%d es correcta y es año bisiesto  \n", dia, mes, anyo);
								}
						else {System.out.println("La fecha no es correcta");}
							}
			else if(28 >= dia && dia > 0) {System.out.printf("La fecha %d/%d/%d es correcta \n", dia, mes, anyo);}
		}	
		break;
		default: 
			System.out.println("La fecha no es correcta");
		}
	}
}
