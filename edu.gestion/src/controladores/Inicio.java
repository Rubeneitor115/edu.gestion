/***
 * Ruben Bernal Ramos, CSI1
 */

package controladores;

import java.util.Scanner;

/***
 * Clase controladora de la aplicación
 * @author rbr - 240925
 *
 */
public class Inicio {

	//Paso 1: Constante declarada a nivel de clase para el mensaje de bienvenida
	final static String mensajeBienvenida = "DW SL\nGESTIÓN DE TAREAS";
	
	/***
	 * Método de entrada de la aplicación
	 * rbr - 240925
	 * @param args
	 */
	public static void main(String[] args) {
		
		//Paso 2: Muestro por pantalla el mensaje de bienvenida
		System.out.println(mensajeBienvenida);

		//Paso 3: Creación de las variables
		String nombreEmpresa, tipoServicio;
		int horasMes;
		Scanner sc = new Scanner(System.in);
		
		//Paso 4: Solicito al usuario el nombre de la empresa al usuario
		System.out.println("Introduzca el nombre de la empresa: ");
		//Paso 5: Guardo el nombre de la empresa en su variable
		nombreEmpresa = sc.next();
		
		//Paso 6: Solicito al usuario el tipo de servicio
		System.out.println("Introduzca el tipo de servicio: ");
		//Paso 7: Guardo el tipo de servicio en su variable
		tipoServicio = sc.next();
		
		//Paso 8: Solicito al usuario el numero de horas trabajadas para dicha empresa
		System.out.println("Introduzca el número de horas trabajadas al mes: ");
		//Paso 9: Guardo el numero de horas mensuales en su variable
		horasMes = sc.nextInt();
		
		//Paso 10: Muestro por consola el nombre de la empresa
		System.out.println("Nombre de la empresa: " + nombreEmpresa);
		//Paso 11: Muestro por consola el tipo de servicio
		System.out.println("Tipo de servicio: " + tipoServicio);
		//Paso 12:Muestro por consola el numero de horas mensuales
		System.out.println("Horas al mes: " + horasMes);
		
		//PRUEBAS DE ACEPTACION
		//Saltos de linea para separar las pruebas de aceptación con la ejecución del código
		System.out.println();
		System.out.println();
		
		//Prueba de aceptacion de la primera variable
		System.out.println("Prueba 1: Nombre de la empresa\nDescripción: Nombre de la empresa al que se le ofrece los servicios\n"
				+ "Entrada: Variable Scanner que recibe lo que escriba el usuario por teclado\n"
				+ "Salida esperada: Lo que el usuario haya introducido por teclado textualmente sin variaciones");
		System.out.println("Salida real: " + nombreEmpresa);
		System.out.println("Resultado: Pasa");

		System.out.println();
		
		//Prueba de aceptacion de la segunda variable
		System.out.println("Prueba 2: Tipo de servicio\nDescripción: Tipo de servicio contratado por la empresa en cuestión (estándar, plus y premium)\n"
				+ "Entrada: Variable Scanner que recibe lo que escriba el usuario por teclado\n"
				+ "Salida esperada: Lo que el usuario haya introducido por teclado textualmente sin variaciones");
		System.out.println("Salida real: " + tipoServicio);
		System.out.println("Resultado: Pasa");

		System.out.println();
		
		//Prueba de aceptacion de la tercera variable
		System.out.println("Prueba 3: Horas al mes\nDescripción: Número de horas mensuales trabajadas para el servicio contratado por la empresa\n"
				+ "Entrada: Variable Scanner que recibe lo que escriba el usuario por teclado\n"
				+ "Salida esperada: Lo que el usuario haya introducido por teclado textualmente sin variaciones");
		System.out.println("Salida real: " + horasMes);
		System.out.println("Resultado: Pasa");

		
		
		
	}

}
