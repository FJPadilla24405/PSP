package tri1.ud2.tarea109.ej2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase maestra que crea varios procesos esclavos para calcular una suma acumulativa
 * @author Padilla
 */
public class MaestroSumadorApp {
	private static final String COMANDO = "java -cp ./bin tri1.ud2.tarea109.ej2.SumadorProcess";
	private static final int NUCLEOS = Runtime.getRuntime().availableProcessors();
	 
	private static List<Process> procesos;

	/**
	 * Main de la aplicacion maestra
	 * @param args Parametros que se le pasan. Dos números para formar un rango para la suma acumulativa
	 */
	public static void main(String[] args) {
		int numMayor = 1;
		int numMenor = 0;
		int total = 0;

		if (args.length >= 2) {
			
			try {
				numMayor = Integer.parseInt(args[0]);
				numMenor = Integer.parseInt(args[1]);
				
				if (numMenor > numMayor) {
					numMayor = Integer.parseInt(args[1]);
					numMenor = Integer.parseInt(args[0]);
				}
			} catch (Exception e) {
				e.printStackTrace();
				System.err.println("ERROR. Introduce dos parámetros que sean números enteros");
			}
			
			if (numMayor - numMenor < 25) {
				ejecutarComando(numMayor, numMenor, 1);
			} else if (numMayor > 100) {
				ejecutarComando(numMayor, numMenor, NUCLEOS);
			} else {
				ejecutarComando(numMayor, numMenor, 2);
			}
			
			waitForAllProcesses();
			
			total = leerEsclavo();
		}
		
		// Imprimimos el resultado
	    System.out.println("La suma acumulativa de " + numMenor + " hasta " + numMayor + " es: " + total);

	}
	
	/**
	 * Método que lanza los procesos especificados
	 * @param numMayor Num del final del rango
	 * @param numMenor Num del principio del rango
	 * @param numProcesos Numero de procesos que se desean lanzar
	 */
	private static void ejecutarComando(int numMayor, int numMenor, int numProcesos) {
		ProcessBuilder builder = new ProcessBuilder(COMANDO.split(" "));

	    // Creamos los procesos
	    procesos = new ArrayList<>();
	    
	    // Para cada proceso
		for (int i = 0; i < numProcesos; i++) {
		      try {
				procesos.add(builder.start());
			  } catch (IOException e) {e.printStackTrace();}
		    }
		
		// Mandamos a los procesos esclavos el numero de puntos que tiene que simular cada uno
		int diferencia = numMayor - numMenor;
		int rango = (diferencia + 1) / numProcesos;
		int vuelta = 0;
		
	    for (Process proceso: procesos) {
	      int inicioRango = numMenor + vuelta * rango;
          int finRango = 0;
          if (vuelta == numProcesos - 1) {
        	  finRango = numMayor;
          } else {
        	  finRango = (inicioRango + rango - 1);
          }
          
	      BufferedWriter escritor = proceso.outputWriter();
	      
	      PrintWriter printer = new PrintWriter(escritor);
	      printer.println(inicioRango+" "+finRango);
	      // 10 a 20 | 2 vueltas | primera vuelta 10 a 15 | segunda vuelta 16 a 20
	      printer.println();
	      printer.flush();
	      vuelta++;
	    }
	}
	
	/**
	 * Metodo que lee los resultados devueltos del proceso esclavo
	 * @return Suma total de las parciales
	 */
	private static int leerEsclavo() {
		int sumaTotal = 0;
	    for (int i = 0; i < procesos.size(); i++) {
	      BufferedReader reader = procesos.get(i).inputReader();
	      String linea = "0";
	      try {
			linea = reader.readLine();
	      } catch (IOException e) {e.printStackTrace();}
	    
	      sumaTotal += Integer.parseInt(linea);
	    }
	    
	    return sumaTotal;
	}
	
	/**
	* Método que espera a que terminen todos los procesos y indica cuando termina cada uno
	*/
	private static void waitForAllProcesses() {
		for (Process proceso : procesos) {
			try {
				int exitCode = proceso.waitFor();
				System.out.println("Proceso " + proceso.pid() + " finalizado con codigo " + exitCode);
			} catch (Exception e) {
				Thread.currentThread().interrupt();
				System.err.println("La espera del proceso " + proceso.pid() + " fue interrumpida");
			}
		}
	}

}
