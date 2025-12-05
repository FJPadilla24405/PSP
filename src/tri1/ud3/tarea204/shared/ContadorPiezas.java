package tri1.ud3.tarea204.shared;

public class ContadorPiezas {
	private int contador;
	
	/**
	 * Constructor que inicia la lista compartida
	 */
	public ContadorPiezas() {
		this.contador = 0;
	}
	
	/**
	 * Método que devuelve la cantidad de pizzas que hay en la bandeja
	 * @return Numero de pizzas en la bandeja
	 */
	public synchronized int insertaPieza() {
		return contador++;
	}
}
