package tri1.ud3.tarea203.threads;

import java.util.Random;

import tri1.ud3.tarea203.shared.Bandeja;

/**
 * Clase worker que representa un cliente que come pizzas
 * @author Padilla
 */
public class ClienteThread implements Runnable{
	private static final int TOTALPIZZAS = 5;
	
	private Bandeja bandeja;
	private Random random = new Random();
	private int pizzasComidas = 0;

	/**
	 * Constructor de la clase
	 * @param bandeja Bandeja compartida de la que sacar pizzas
	 */
	public ClienteThread(Bandeja bandeja) {
		this.bandeja = bandeja;
	}
	
	@Override
	/**
	 * Mientras el cliente no haya comido un total de pizzas no irá a casa
	 */
	public void run() {
		while(pizzasComidas < TOTALPIZZAS) {
			comerPizza();
		}
	}
	
	/**
	 * Comprueba que en la bandeja hay pizzas y las come o espera. En todo caso siempre se da un paseo antes de volver.
	 */
	private void comerPizza() {
		System.out.println(Thread.currentThread().getName()+" ha entrado en la tienda");
		if (bandeja.getNumPizzas() <= 0) {
			System.out.println(Thread.currentThread().getName()+ " no ha encontrado pizzas para comer");
			paseo(10000, 15001);
		} else if (pizzasComidas < TOTALPIZZAS-1) {
			bandeja.removePizza();
			pizzasComidas++;
			System.out.println(Thread.currentThread().getName()+ " se ha comido una pizza. Lleva ya "+pizzasComidas+" pizzas comidas");
			paseo(20000, 30001);
		} else {
			bandeja.removePizza();
			pizzasComidas++;
			System.out.println(Thread.currentThread().getName()+ " se ha comido una pizza. Lleva ya "+pizzasComidas+" pizzas comidas");
		}
	}
	
	/**
	 * Detiene el hilo un numero aleatorio de tiempo en un determinado rango
	 * @param num1 Inicio del rango
	 * @param num2 Final del rango
	 */
	private void paseo(int num1, int num2) {
		System.out.println(Thread.currentThread().getName()+ " ha salido de la tienda y se va a dar un paseo");
		try {Thread.sleep(random.nextInt(num1, num2));} catch (InterruptedException e) {e.printStackTrace();}
		System.out.println(Thread.currentThread().getName()+ " ha terminado su paseo");
	}

}
