package tri1.ud2.tarea109.ej3;

import java.io.*;
import java.util.*;

public class MaestroSumador {
	private static final String COMANDO = "java -cp ./bin tri1.ud2.tarea109.ej3.SumadorArchivo";
	
	private static List<Process> procesos;

    public static void main(String[] args) throws Exception {
        String[] archivos = {
            "datos/informatica.txt",
            "datos/gerencia.txt",
            "datos/contabilidad.txt",
            "datos/comercio.txt",
            "datos/rrhh.txt"
        };

        ejecutarComando(archivos);
        
        waitForAllProcesses();

        // Esperar a que todos terminen y sumar resultados
        long sumaTotal = 0;
        for (int i = 0; i < procesos.size(); i++) {
            int parcial = leerEsclavo(procesos.get(i));

            System.out.println("La suma parcial de " + archivos[i] + " es " + parcial);
            sumaTotal += parcial;
        }

        System.out.println("Suma total: " + sumaTotal);
    }
    
    private static void ejecutarComando(String[] archivos) {
		ProcessBuilder builder = new ProcessBuilder(COMANDO.split(" "));

	    // Creamos los procesos
	    procesos = new ArrayList<>();
	    
	    // Para cada proceso
		for (int i = 0; i < archivos.length; i++) {
		      try {
				procesos.add(builder.start());
			  } catch (IOException e) {e.printStackTrace();}
		    }
		
		int vuelta = 0;
		
	    for (Process proceso: procesos) {
	      BufferedWriter escritor = proceso.outputWriter();
	      PrintWriter printer = new PrintWriter(escritor);
	      printer.println(archivos[vuelta]);
	      printer.println();
	      printer.flush();
	      vuelta++;
	    }
	}

    private static int leerEsclavo(Process proceso) {
		int resultado = 0;
		
		BufferedReader reader = proceso.inputReader();
	      String linea = "0";
	      try {
			linea = reader.readLine();
			resultado = Integer.parseInt(linea);
	      } catch (IOException e) {e.printStackTrace();}
	    
	    return resultado;
	}
    
    /**
	   * Método que espera a que terminen todos los procesos e indica cuando termina cada uno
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
