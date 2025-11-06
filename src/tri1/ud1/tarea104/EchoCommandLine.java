package tri1.ud1.tarea104;

public class EchoCommandLine {

	public static void main(String[] args) {
		
		//Imprime por consola los parámetros recibidos
		mostrarParametros(args);

	}
	
	/**
	 * Método que imprime por consola los contenidos de un array de Strings
	 * @param args Array necesario del que se mostrarán los contenidos
	 */
	public static void mostrarParametros(String[] args) {
		for (int i = 0; i < args.length; i++) {
			System.out.println(args[i]);
		}
	}

}
