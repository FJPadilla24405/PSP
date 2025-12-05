package tri1.ud3.tarea202;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que crea distintos hilos para calcular los números primos en un rango determinado
 * @author Padilla
 */
public class CalculaPrimosCompartidosApp {
	private static final int NUCLEOS = Runtime.getRuntime().availableProcessors();
	
	private static List<Thread> hilos = new ArrayList<>();

	/**
	 * Método main de la aplicación. Si no se especifican parámetros, o son incorrectos, se usarán valores por defecto
	 * @param args n Inicio del rango, N fin del rango, V num de hilos a crear
	 */
	public static void main(String[] args) {
		long inicio = System.currentTimeMillis();
	    long numMenor = 0;
	    long numMayor = 0;
	    
	    //Comprueba que los parámetros introducidos son correctos si se introducen
	    if (args.length > 1) {
	    	try {
	    		numMenor = Long.parseLong(args[0]);
		    	numMayor = Long.parseLong(args[1]);
		    	
		    	if (numMenor < numMayor) {
		    		lanzarHilos(numMenor, numMayor);
		    	    
		    	    // Lanzamos los hilos
		    	 	for (Thread hilo : hilos) {
		    	 		hilo.start();;
		    	 		System.out.println(hilo.getName() +" iniciado");
		    	 	}
		    	 	
		    	 	//Esperamos a que los hilos terminen
		    	 	for (Thread hilo : hilos) {
		    	 		try {
		    	 			hilo.join();
		    	 			System.out.println(hilo.getName() +" terminado");
		    	 		} catch (Exception e) {e.printStackTrace();}
		    	 	}

		    	    // Obtenemos los numeros primos
		    	 	System.out.print("Números primos encontrados entre " + numMenor + " y " + numMayor + ": ");
		    	 	ListaCompartida.ordenar();
		    	    for (long primo : ListaCompartida.getLista()) {
		    	    	if (ListaCompartida.getIndex(primo) == ListaCompartida.getSize()-1) {
		    	    		System.out.print(primo + "\n" + ListaCompartida.getSize() + " números encontrados en " + (System.currentTimeMillis()-inicio) + " ms" );
		    	    	} else {
		    	    		System.out.print(primo + ", ");
		    	    	}
		    	    	
		    	    }
		    	} else {
		    		System.out.println("ERROR. El segundo número introducido debe ser mayor que el primero. Finalizando aplicación...");
		    	}
	    	}catch(Exception e) {
	    		System.out.println("ERROR. Alguno de los parámetros introducidos del rango no es un valor válido. Finalizando aplicación...");
	    	}
	    } else {
	    	System.out.println("ERROR. No se han introducido suficientes parámetros. Finalizando aplicación...");
	    }
	}
	
	private static void lanzarHilos(long numMenor, long numMayor) {
		// Calculamos el rango para poder dividir la carga por los hilos
		long diferencia = numMayor - numMenor;
	  	long rango = (diferencia + 1) / NUCLEOS;
	 	 	
	    // Para cada hilo
	 	for (long i = 0; i < NUCLEOS; i++) {
	 		long inicioRango = numMenor + i * rango;
	        long finRango = 0;
	        if (i == NUCLEOS - 1) {
	        	finRango = numMayor;
	        } else {
	        	finRango = (inicioRango + rango - 1);
	        }
	        PrimosRunnable runnable = new PrimosRunnable(inicioRango, finRango);
	        Thread hilo = new Thread(runnable, "Hilo "+i);
	        hilos.add(hilo);
	 	}
	}
}
