package tri1.ud3.tarea204.threads;

import java.util.Random;
import java.util.concurrent.BlockingQueue;

import tri1.ud3.tarea204.shared.ContadorPiezas;

public class GeneradorPiezas implements Runnable{
	private int idProductor;
	private ContadorPiezas contadorPiezas;
	private BlockingQueue<Integer> cola;
	private Random random = new Random();
	
	private static int contadorInterno = 0;

	/**
	 * Constructor de la clase
	 * @param bandeja Bandeja compartida para añadir pizzas
	 * @param numClientes Numero de clientes total que estan comiendo pizzas
	 */
	public GeneradorPiezas(int idProductor, ContadorPiezas contadorPiezas, BlockingQueue<Integer> cola) {
		this.idProductor = idProductor;
		this.contadorPiezas = contadorPiezas;
		this.cola = cola;
	}
	
	/**
	 * Crea pizzas siempre y cuando queden clientes comiendo pizzas
	 */
	@Override
	public void run() {
		while(contadorInterno < 10) {
			generarPieza();
		}
	}
	
	/**
	 * Crea una pizza y despues de cierto tiempo en el que termina de prepararse la añade a una bandeja
	 */
	private void generarPieza() {
		contadorInterno++;
		System.out.println("PRODUCE: P" + idProductor + " fabricando su " + contadorInterno + "ª pieza");
		try {
			Thread.sleep(random.nextInt(5000, 10001));
			cola.put(contadorInterno);
		} catch (InterruptedException e) {e.printStackTrace();}
		System.out.println("PRODUCE: P" + idProductor + " añade la pieza, ahora hay " + contadorPiezas.insertaPieza() +" piezas en la cola compartida");
	}

}
