package tri1.ud3.tarea204;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

import tri1.ud3.tarea203.shared.Bandeja;
import tri1.ud3.tarea203.threads.ClienteThread;
import tri1.ud3.tarea203.threads.PizzeroThread;
import tri1.ud3.tarea204.shared.ContadorPiezas;
import tri1.ud3.tarea204.threads.Ensamblador;
import tri1.ud3.tarea204.threads.GeneradorPiezas;

public class FabricaCentral {
	private static final int PIEZAS = 5;
	
	private static List<Thread> productores = new ArrayList<>();
	private static List<Thread> consumidores = new ArrayList<>();

	public static void main(String[] args) {
		BlockingQueue<Integer> lista = new ArrayBlockingQueue<Integer>(PIEZAS);
		ContadorPiezas contador = new ContadorPiezas();
		int numProductores = 3;
		int numConsumidores = 1;
		
		// Si los parámetros se han introducido y son correctos sustituye los valores por defecto por los valores de los parámetros
		if(args.length > 0) {
			try{numProductores = Integer.parseInt(args[0]);}catch(Exception e) {};
			if(args.length == 2) {
				try{numConsumidores = Integer.parseInt(args[1]);}catch(Exception e) {};
			}
		}
		
		lanzarProductores(numProductores, contador, lista);
		lanzarConsumidores(numConsumidores, lista);
		startHilos();
		endHilos();
	}
	
	/**
	 * Método que crea los hilos pizzeros
	 * @param num Numero de pizzeros a crear
	 * @param bandeja Bandeja compartida
	 * @param numClientes Numero de clientes para que los pizzeros sepan cuando acabar
	 */
	private static void lanzarProductores(int num, ContadorPiezas contador, BlockingQueue<Integer> lista) {
	 	for (int i = 1; i <= num; i++) {
	        GeneradorPiezas runnable = new GeneradorPiezas(i, contador, lista);
	        Thread hilo = new Thread(runnable, "P"+i);
	        productores.add(hilo);
	 	}
	}
	
	/**
	 * Método que crea los hilos clientes
	 * @param num Numero de clientes a crear
	 * @param bandeja Bandeja compartida
	 */
	private static void lanzarConsumidores(int num, BlockingQueue<Integer> lista) {
	 	for (long i = 1; i <= num; i++) {
	        Ensamblador runnable = new Ensamblador(lista);
	        Thread hilo = new Thread(runnable, "E"+i);
	        consumidores.add(hilo);
	 	}
	}
	
	/**
	 * Método que inicia los pizzeros y clientes
	 */
	private static void startHilos() {
		for (Thread hilo : productores) {
	 		hilo.start();;
	 		System.out.println(hilo.getName() +" ha empezado a producir");
	 	}
		for (Thread hilo : consumidores) {
	 		hilo.start();;
	 		System.out.println(hilo.getName() +" ha empezado a consumir");
	 	}
	}
	
	/**
	 * Método que espera a que todos los clientes y pizzeros terminen
	 */
	private static void endHilos() {
		for (Thread hilo : consumidores) {
	 		try {
	 			hilo.join();
	 			System.out.println(hilo.getName() +" ha terminado de consumir");
	 		} catch (Exception e) {e.printStackTrace();}
	 	}
		for (Thread hilo : productores) {
	 		try {
	 			hilo.join();
	 			System.out.println(hilo.getName() +" ha terminado de producir");
	 		} catch (Exception e) {e.printStackTrace();}
	 	}
	}

}
