package tri1.ud2.tarea109.ej3;

import java.io.*;

/**
 * Clase esclava que lee los contenidos de un archivo y suma los numeros contenidos
 * @author Usuario
 */
public class SumadorArchivo {
	
	/**
	 * Main de la aplicacion esclava
	 * @param args Parámetros
	 */
    public static void main(String[] args) {
    	// Obtenemos el reader
	    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
	    int numSalida = 0;
	    
	    String linea;
	    try {
	      while (!(linea = reader.readLine()).isEmpty()) {
	    	  
	    	  numSalida = sumaContenidos(linea);
	      }
	    } catch (Exception e) {e.printStackTrace();}
	    
	    // Devuelve el numero de repeticiones de la vocal
	    System.out.println(numSalida);
	}
	
    /**
     * Método que suma los contenidos leidos de un archivo
     * @param archivo
     * @return Suma de los contenidos
     */
    private static int sumaContenidos(String archivo) {
		int salida = 0;
		
		try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
			String linea1=null;
			
			while ((linea1 = reader.readLine()) != null) { //lee a partir de la segunda linea
				if (linea1 != null) {
					salida += Integer.parseInt(linea1);
				}	 
			}
			reader.close();
			
		} catch (Exception e) {e.printStackTrace();};
			
		return salida;
	}
}
