package psp.unidad01.relacion05c;

public class Ejercicio03 {

	/**
	 * Imprime por pantalla los parámetros introducidos
	 * @param args Parámetros que deben de ser mínimo 1
	 */
	public static void main(String[] args) {
		
		if (args.length < 1) {
			System.out.println("Error. Debe introducir mínimo un parámetro.");
		} else {
			for(String parametro : args) {
				System.out.println(parametro.toUpperCase());
			}
		}

	}

}
