package tri1.ud3.tarea203.threads;

import java.util.Random;

import tri1.ud3.tarea203.PizzeriaLuigi;
import tri1.ud3.tarea203.shared.Bandeja;
import tri1.ud3.tarea203.shared.Pizza;

/**
 * Clase worker que representa un pizzero que hace pizzas y las mete en un bandeja para los clientes
 * @author Padilla
 */
public class PizzeroThread implements Runnable{
	private Bandeja bandeja;
	private int numClientes;
	private Pizza pizza;
	private Random random = new Random();

	/**
	 * Constructor de la clase
	 * @param bandeja Bandeja compartida para añadir pizzas
	 * @param numClientes Numero de clientes total que estan comiendo pizzas
	 */
	public PizzeroThread(Bandeja bandeja, int numClientes) {
		this.bandeja = bandeja;
		this.numClientes = numClientes;
	}
	
	/**
	 * Crea pizzas siempre y cuando queden clientes comiendo pizzas
	 */
	@Override
	public void run() {
		while(PizzeriaLuigi.clientesTerminados < numClientes) {
			crearPizza();
		}
	}
	
	/**
	 * Crea una pizza y despues de cierto tiempo en el que termina de prepararse la añade a una bandeja
	 */
	private void crearPizza() {
		pizza = new Pizza();
		System.out.println(Thread.currentThread().getName() + " está preparando una pizza");
		try {Thread.sleep(random.nextInt(5000, 10001));} catch (InterruptedException e) {e.printStackTrace();}
		bandeja.addPizza(pizza);
		System.out.println(Thread.currentThread().getName() + " ha terminado una pizza y puesto en bandeja. Hay "+bandeja.getNumPizzas()+" pizzas en la bandeja");
	}

}
