package tri1.ud2.tarea109.ej1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que devuelve la cantidad de veces que aparecen las vocales en un determinado fichero especificado por parámetros llamando a un proceso esclavo
 * @author Padilla
 */
public class CuentaVocalesAPP {

  private static final String[] VOCALES = {"a","e","i","o","u"};		
  private static final String COMANDO = "java -cp ./bin tri1.ud2.tarea109.ej1.CuentaLetraAPP";
  private static List<Process> procesos;
  
  /**
   * Clase principal del programa maestro
   * @param args Parámetros que se le pasan. En este caso el nombre del archivo
   * @throws Exception
   */
  public static void main(String[] args){
	long inicio = System.currentTimeMillis();
    // Creamos la factoria
	  String archivo = "el_quijote.txt";
	if (args.length > 0) {
		archivo = args[0];
	}
	
    ProcessBuilder builder = new ProcessBuilder((COMANDO + " " + archivo).split(" "));

    // Creamos los procesos
    procesos = new ArrayList<>();
    
    // Para cada proceso
	for (int i = 0; i < 5; i++) {
	      try {
			procesos.add(builder.start());
		  } catch (IOException e) {e.printStackTrace();}
	    }
	// Mandamos a los procesos esclavos el numero de puntos que tiene que simular cada uno
	int vueltas = 0;
    for (Process proceso: procesos) {
      BufferedWriter escritor = proceso.outputWriter();
      PrintWriter printer = new PrintWriter(escritor);
      printer.println(VOCALES[vueltas]);
      printer.println();
      printer.flush();
      vueltas++;
    }
    
    waitForAllProcesses();
    
    // Leo los resultados desde los esclavos
    int sumaVocales = 0;
    for (int i = 0; i < procesos.size(); i++) {
      BufferedReader reader = procesos.get(i).inputReader();
      String[] linea = {"0", "0"};
      try {
		linea = reader.readLine().split(" ");
      } catch (IOException e) {e.printStackTrace();}
      
      System.out.println("Se ha encontrado la letra " + VOCALES[i] + " un total de -" + linea[0] + "- veces en el archivo " + archivo + "; El tiempo total del programa fue: "
    		  			 + linea[1] + " ms");
      sumaVocales += Integer.parseInt(linea[0]);
    }
    
    // Imprimimos el resultado
    System.out.println("Se han encontrado un total de: " + sumaVocales + " vocales.");
    System.out.println("El tiempo total del programa fue: " + (System.currentTimeMillis() - inicio) + " ms");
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
