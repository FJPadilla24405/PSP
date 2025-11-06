package tri1.ud1.tarea108;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que devuelve una estimacion de pi por el metodo montecarlo dadas un numero de puntos y de procesos
 * @author Padilla
 */
public class MaestroApp {

  private static final String COMANDO = "java -cp ./bin tri1.ud1.tarea108.EsclavoApp";
  
  public static void main(String[] args) throws Exception {
    // Creamos la factoria
    ProcessBuilder builder = new ProcessBuilder(COMANDO.split(" "));
    long inicio = System.currentTimeMillis();

    // Creamos los procesos
    List<Process> procesos = new ArrayList<>();
    
    // Para cada proceso
    try {
    	int numProcesos = Integer.parseInt(args[1]);
    	for (int i = 0; i < numProcesos; i++) {
    	      procesos.add(builder.start());
    	    }
    	
    	int puntosTotal = Integer.parseInt(args[0]);
    	int vuelta = 0;
    	// Mandamos a los procesos esclavos el numero de puntos que tiene que simular cada uno
        for (Process proceso: procesos) {
          BufferedWriter escritor = proceso.outputWriter();
          PrintWriter printer = new PrintWriter(escritor);
          for (int i = vuelta * (puntosTotal / numProcesos); i < ((vuelta + 1) * (puntosTotal / numProcesos)); i++) {
            printer.println((vuelta + 1) * (puntosTotal / numProcesos));
          }
          printer.println();
          printer.flush();
          vuelta++;
        }
        
        // Leo los resultados desde los esclavos
        double sumaPi = 0;
        for (int i = 0; i < procesos.size(); i++) {
          BufferedReader reader = procesos.get(i).inputReader();
          String linea = reader.readLine();
          sumaPi += Double.parseDouble(linea);
        }
        
        // Imprimimos el resultado
        double fin = (double)(System.currentTimeMillis() - inicio)/1000;
        System.out.println("El numero pi estimado es: " + (sumaPi/numProcesos));
        System.out.println(puntosTotal + " puntos simulados en " + fin + " segundos usando " + numProcesos + " nucleos");
     } catch (Exception e) {
    	e.printStackTrace();
    	System.out.println("Ha ocurrido un error. Comprueba que has pasado dos parámetros numéricos");
    }
  }

}
