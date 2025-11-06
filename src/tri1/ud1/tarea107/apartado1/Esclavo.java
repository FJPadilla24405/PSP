package tri1.ud1.tarea107.apartado1;

import java.util.Random;
import java.util.Scanner;

/**
 * Proceso esclavo que lee la entrada de un proceso maestro y devuelve el texto recibido en mayusculas, minusculas o capitalizada
 * @author Padilla
 */
public class Esclavo {

	/**
	 * Main de la aplicación
	 * @param args Parámetros que se le pueden pasar
	 */
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        Random random = new Random();
        String linea = " ";
        
        while (linea != null || linea != "") {
        	linea = sc.nextLine();
        	int eleccion = random.nextInt(3);
        	
        	//Dependiendo del numero que salga del random hará una de las tres posibles operaciones
        	if(eleccion == 0) {
        		linea = linea.toUpperCase();
        	} else if(eleccion == 1) {
        		linea = linea.toLowerCase();
        	} else if(eleccion == 2) {
        		linea = capitalizar(linea);
        	}
        	
        	//Saca por salida estandar el resultado
        	System.out.println(linea);
            System.out.flush();
        }
        
        sc.close();

	}
	
	/**
	 * Método que devuelve un texto con la primera letra en mayúsculas y el resto en minúsculas
	 * @param Linea Texto a capitalizar
	 * @return El texto que se ha pasado con la primera letra en mayúsculas y el resto en minúsculas
	 */
	private static String capitalizar(String linea) {
		String resultado = linea.trim();
		
		return resultado.substring(0, 1).toUpperCase()+resultado.substring(1).toLowerCase();
	}

}
