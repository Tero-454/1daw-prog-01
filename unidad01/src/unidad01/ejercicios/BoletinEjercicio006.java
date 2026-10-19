package unidad01.ejercicios;

import java.util.Scanner;

public class BoletinEjercicio006 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime un número de alumnos: ");
		int alumnos = sc.nextInt();
		
		double costeTotal = 0.0;
		double costePorAlumno = 0.0;
		
		if(alumnos >= 100) {
			costePorAlumno = 65;
			costeTotal = alumnos * costePorAlumno;
		
		}
		else if(alumnos >= 50 && alumnos <=99) {
			costePorAlumno = 70;
			costeTotal = alumnos * costePorAlumno;
			
		}
		else if(alumnos >= 30 && alumnos <=49) {
			costePorAlumno = 95;
			costeTotal = alumnos * costePorAlumno;
			
		}
		else if(alumnos < 30 && alumnos > 0 ) {
			costePorAlumno = 4000;
			costeTotal = alumnos / costePorAlumno;	
		}
		else {System.out.println("Tienes que introducir un numero de alumnos");}
		
	}

	
}
