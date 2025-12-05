package tri1.ud3.tarea203.shared;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa una bandeja compartida donde se añaden y quitan pizzas
 * @author Padilla
 */
public class Bandeja {
	private List<Pizza> listaCompartida;
	
	/**
	 * Constructor que inicia la lista compartida
	 */
	public Bandeja() {
		this.listaCompartida = new ArrayList<Pizza>();
	}
	
	/**
	 * Método que devuelve la cantidad de pizzas que hay en la bandeja
	 * @return Numero de pizzas en la bandeja
	 */
	public synchronized int getNumPizzas() {
		return listaCompartida.size();
	}
	
	/**
	 * Método que quita una pizza de la bandeja
	 */
	public synchronized void removePizza() {
		listaCompartida.removeFirst();
	}
	
	/**
	 * Método que añade una pizza a la bandeja
	 * @param pizza
	 */
	public synchronized void addPizza(Pizza pizza) {
		listaCompartida.add(pizza);
	}

}
