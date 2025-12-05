package tri1.ud3.tarea201;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que crea distintos hilos para calcular los números primos en un rango determinado
 * @author Padilla
 */
public class PrimoMain {

	/**
	 * Método main de la aplicación. Si no se especifican parámetros, o son incorrectos, se usarán valores por defecto
	 * @param args n Inicio del rango, N fin del rango, V num de hilos a crear
	 */
	public static void main(String[] args) {
		long inicio = System.currentTimeMillis();
		// Creamos el contador compartido
	    List<Long> listaCompartida = new ArrayList<>();
	    List<HiloPrimos> hilos = new ArrayList<>();
	    long numMayor = 100;
	    long numMenor = 0;
	    long numVueltas = 2;
	    
	    //Comprueba que los parámetros introducidos son correctos si se introducen
	    if (args.length > 1) {
	    	try {
	    		numMenor = (Long.parseLong(args[0]) < Long.parseLong(args[1]))? Long.parseLong(args[0]) : Long.parseLong(args[1]);
		    	numMayor = (Long.parseLong(args[0]) < Long.parseLong(args[1]))? Long.parseLong(args[1]) : Long.parseLong(args[0]);
	    	}catch(Exception e) {
	    		System.err.println("ERROR. Alguno de los parámetros introducidos del rango no es un valor válido. Usando valores por defecto.");
	    	}
	    	try {
	    		if (args.length > 2) {
		    		numVueltas = Integer.parseInt(args[2]);
		    	}
	    	}catch(Exception e) {
	    		System.err.println("ERROR. El parámetro para el número de hilos a crear no es un valor válido. Usando valores por defecto.");
	    	}
	    }
	    
	    // Calculamos el rango para poder dividir la carga por los hilos
	 	long diferencia = numMayor - numMenor;
	  	long rango = (diferencia + 1) / numVueltas;
	 	 	
	    // Para cada hilo
	 	for (long i = 0; i < numVueltas; i++) {
	 		long inicioRango = numMenor + i * rango;
	        long finRango = 0;
	        if (i == numVueltas - 1) {
	        	finRango = numMayor;
	        } else {
	        	finRango = (inicioRango + rango - 1);
	        }
	        HiloPrimos hilo = new HiloPrimos(inicioRango, finRango, listaCompartida);
	        hilos.add(hilo);
	 	}
	    
	    // Lanzamos los hilos
	 	for (HiloPrimos hilo : hilos) {
	 		hilo.start();
	 		System.out.println("Hilo " + hilo.threadId() +" iniciado");
	 	}
	 	
	 	//Esperamos a que los hilos terminen
	 	for (HiloPrimos hilo : hilos) {
	 		try {
	 			hilo.join();
	 			System.out.println("Hilo " + hilo.threadId() +" terminado");
	 		} catch (Exception e) {e.printStackTrace();}
	 	}

	    // Obtenemos los numeros primos
	 	System.out.print("Números primos encontrados entre " + numMenor + " y " + numMayor + ": ");
	    for (long primo : listaCompartida) {
	    	if (listaCompartida.indexOf(primo) == listaCompartida.size()-1) {
	    		System.out.print(primo + "\n" + listaCompartida.size() + " números encontrados en " + (System.currentTimeMillis()-inicio) + " ms" );
	    	} else {
	    		System.out.print(primo + ", ");
	    	}
	    	
	    }
	}

}