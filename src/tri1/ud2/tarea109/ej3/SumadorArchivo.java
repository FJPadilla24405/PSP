package tri1.ud2.tarea109.ej3;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;

public class SumadorArchivo {
    public static void main(String[] args) {
    	// Obtenemos el reader
	    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
	    int numSalida = 0;
	    
	    String linea;
	    try {
	      while (!(linea = reader.readLine()).isEmpty()) {
	    	  numInicio = Integer.parseInt(linea.split(" ")[0]);
	    	  numFinal = Integer.parseInt(linea.split(" ")[1]);
	    	  
	    	  numSalida = sumaAcumulativa(numInicio, numFinal);
	      }
	    } catch (Exception e) {e.printStackTrace();}
	    
	    // Devuelve el numero de repeticiones de la vocal
	    System.out.println(numSalida);
	}
	
    private static int sumaContenidos(String archivo) {
		int salida = 0;
		
		try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
			reader.readLine(); // lee la primera linea
			String linea1=null;
			
			while ((linea1 = reader.readLine()) != null) { //lee a partir de la segunda linea
				if (linea1 != null) {
					salida += Integer.parseInt(linea1);
				}	 
			}
			reader.close();
			
		} catch (Exception e) {e.printStackTrace();};
		System.out.println("Archivo CSV leido correctamente");
			
		return salida;
	}
}
