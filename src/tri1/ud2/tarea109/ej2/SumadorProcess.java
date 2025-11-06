package tri1.ud2.tarea109.ej2;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class SumadorProcess {

	public static void main(String[] args) {
	    // Obtenemos el reader
	    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
	    int numSalida = 0;
	    int numInicio = 0;
	    int numFinal = 0;
	    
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
	
	private static int sumaAcumulativa(int numInicio, int numFinal) {
		int total = 0;
		
		for (int i = numInicio; i <= numFinal; i++) {
			total += i;
		}
		
		return total;
	}

}
