package tri1.ud3.tarea203;

import java.util.ArrayList;
import java.util.List;

import tri1.ud3.tarea203.shared.Bandeja;
import tri1.ud3.tarea203.threads.ClienteThread;
import tri1.ud3.tarea203.threads.PizzeroThread;

/**
 * Clase que representa una pizzeria donde clientes entran a comer pizza que preparan unos pizzeros
 * @author Padilla
 */
public class PizzeriaLuigi {
	private static List<Thread> pizzeros = new ArrayList<>();
	private static List<Thread> clientes = new ArrayList<>();
	
	/**
	 * Contador de clientes que han terminado de comer pizzas
	 */
	public static int clientesTerminados = 0;

	/**
	 * Metodo main de la clase
	 * @param args Parámetros opcionales n número de pizzeros, N número de clientes
	 */
	public static void main(String[] args) {
		Bandeja bandeja = new Bandeja();
		int numPizzeros = 2;
		int numClientes = 5;
		
		// Si los parámetros se han introducido y son correctos sustituye los valores por defecto por los valores de los parámetros
		if(args.length > 0) {
			try{numPizzeros = Integer.parseInt(args[0]);}catch(Exception e) {};
			if(args.length == 2) {
				try{numClientes = Integer.parseInt(args[1]);}catch(Exception e) {};
			}
		}
		
		lanzarPizzeros(numPizzeros, bandeja, numClientes);
		lanzarClientes(numClientes, bandeja);
		startHilos();
		endHilos();
	}
	
	/**
	 * Método que crea los hilos pizzeros
	 * @param num Numero de pizzeros a crear
	 * @param bandeja Bandeja compartida
	 * @param numClientes Numero de clientes para que los pizzeros sepan cuando acabar
	 */
	private static void lanzarPizzeros(int num, Bandeja bandeja, int numClientes) {
	 	for (long i = 1; i <= num; i++) {
	        PizzeroThread runnable = new PizzeroThread(bandeja, numClientes);
	        Thread hilo = new Thread(runnable, "Pizzero "+i);
	        pizzeros.add(hilo);
	 	}
	}
	
	/**
	 * Método que crea los hilos clientes
	 * @param num Numero de clientes a crear
	 * @param bandeja Bandeja compartida
	 */
	private static void lanzarClientes(int num, Bandeja bandeja) {
	 	for (long i = 1; i <= num; i++) {
	        ClienteThread runnable = new ClienteThread(bandeja);
	        Thread hilo = new Thread(runnable, "Cliente "+i);
	        clientes.add(hilo);
	 	}
	}
	
	/**
	 * Método que inicia los pizzeros y clientes
	 */
	private static void startHilos() {
		for (Thread hilo : pizzeros) {
	 		hilo.start();;
	 		System.out.println(hilo.getName() +" ha empezado a trabajar");
	 	}
		for (Thread hilo : clientes) {
	 		hilo.start();;
	 		System.out.println(hilo.getName() +" ha salido de casa");
	 	}
	}
	
	/**
	 * Método que espera a que todos los clientes y pizzeros terminen
	 */
	private static void endHilos() {
		for (Thread hilo : clientes) {
	 		try {
	 			hilo.join();
	 			System.out.println(hilo.getName() +" ha terminado de comer y se va a casa");
	 			clientesTerminados++;
	 		} catch (Exception e) {e.printStackTrace();}
	 	}
		for (Thread hilo : pizzeros) {
	 		try {
	 			hilo.join();
	 			System.out.println(hilo.getName() +" termina de trabajar y se va a casa");
	 		} catch (Exception e) {e.printStackTrace();}
	 	}
	}
}
