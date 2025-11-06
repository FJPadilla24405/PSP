package tri1.ud2.tarea109.ej1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;

/**
 * Clase esclavo que cuenta las veces que se repite una letra en un archivo
 * @author Padilla
 */
public class CuentaLetraAPP {

  public static void main(String[] args) {
	long inicio = System.currentTimeMillis();
    // Obtenemos el reader
    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    String archivo = args[0];
    int numSalida = 0;
    
    String linea;
    try {
      while (!(linea = reader.readLine()).isEmpty()) {
    	  // Conseguimos las repeticiones de la vocal
    	  numSalida = readFile(archivo, linea);
      }
    } catch (Exception e) {e.printStackTrace();}
    
    // Devuelve el numero de repeticiones de la vocal
    System.out.println(numSalida+" "+(System.currentTimeMillis()-inicio));
  }
  
  /**
   * Metodo que lee un archivo y cuenta el numero de veces que se repite una letra en especifico
   * @param archivo
   * @param vocal
   * @return Numero de veces que se repite una letra determinada
   */
  private static int readFile(String archivo, String vocal) {
		String[] lineas = {};
		String linea = "";
		int numRepeticiones = 0;
		
		try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {		
			while ((linea = reader.readLine()) != null) {
				if (linea != null) {
					lineas = linea.toLowerCase().split("");
					
					for (String letra : lineas) {
						if (letra.equals(vocal)) {
							numRepeticiones++;
						}
					}
				}	 
			}
			
		} catch (Exception e) {e.printStackTrace();};
			
		return numRepeticiones;
	}

}
