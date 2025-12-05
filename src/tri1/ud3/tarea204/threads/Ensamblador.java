package tri1.ud3.tarea204.threads;

import java.util.Random;
import java.util.concurrent.BlockingQueue;

import tri1.ud3.tarea204.shared.ContadorPiezas;

public class Ensamblador implements Runnable{
	private String nombre;
	private BlockingQueue<Integer> cola;
	private Random random = new Random();
	
	private static int contadorInterno = 0;

	/**
	 * Constructor de la clase
	 * @param bandeja Bandeja compartida para añadir pizzas
	 * @param numClientes Numero de clientes total que estan comiendo pizzas
	 */
	public Ensamblador(String nombre, BlockingQueue<Integer> cola) {
		this.nombre = nombre;
		this.cola = cola;
	}
	
	/**
	 * Crea pizzas siempre y cuando queden clientes comiendo pizzas
	 */
	@Override
	public void run() {
		for(int i = 0; i < 30; i++) {
			ensamblar();
		}
	}
	
	/**
	 * Crea una pizza y despues de cierto tiempo en el que termina de prepararse la añade a una bandeja
	 */
	private void ensamblar() {
		contadorInterno++;
		System.out.println("CONSUME: " + nombre + " fabricando su " + contadorInterno + "ª pieza");
		try {
			Thread.sleep(random.nextInt(5000, 10001));
			cola.put(contadorInterno);
		} catch (InterruptedException e) {e.printStackTrace();}
		System.out.println("PRODUCE: P" + idProductor + " añade la pieza, ahora hay " + contadorPiezas.insertaPieza() +" piezas en la cola compartida");
	}

}
