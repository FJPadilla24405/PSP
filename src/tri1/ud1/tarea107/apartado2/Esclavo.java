package tri1.ud1.tarea107.apartado2;

import java.util.Scanner;

/**
 * Aplicación que manda la suma de los números que le mande un proceso maestro
 * @author Padilla
 */
public class Esclavo {

	/**
	 * Main del esclavo
	 * @param args Parámetros que se le pueden pasar
	 */
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        
        String total = String.valueOf(sumarNumeros(sc));
        
        //Saca por salida estandar el resultado
    	System.out.println(total);
        System.out.flush();
        
        sc.close();
	}
	
	/**
	 * Método que suma los números que lea por la entrada estandar
	 * @param sc Scanner que lee los datos recibidos
	 * @return Número entero que representa la suma de todos los numeros recibidos
	 */
	private static int sumarNumeros(Scanner sc) {
		String linea = "1";
		int total = 0;
		
		while (linea != null && !linea.isEmpty()) {
        	linea = sc.nextLine().trim();
        	
        	if (linea != null && !linea.isEmpty()) {
        		total += Integer.parseInt(linea);
        	}
		}	
		return total;
	}
}
