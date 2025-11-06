package tri1.ud1.tarea104;

public class EchoCommandLineMandatory {

	public static void main(String[] args) {
		
		// Condicional que imprime por consola los parámetros recibidos si se han introducido dos o más parámetros
		if (args.length >= 2) {
			EchoCommandLine.mostrarParametros(args);
		} else {
			System.out.println("Error. Introduce dos parámetros como mínimo.");
		}

	}

}
