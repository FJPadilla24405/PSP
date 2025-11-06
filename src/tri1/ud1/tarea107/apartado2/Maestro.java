package tri1.ud1.tarea107.apartado2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.Random;

/**
 * Aplicación maestra que manda 1000 numeros a un proceso esclavo y muestra por pantalla la suma de todos los números
 * @author Padilla
 */
public class Maestro {
	/**
	 * Variable constante con el comando que queremos que se ejecute
	 */
	private static final String COMANDO = "java -cp ./bin tri1.ud1.tarea107.apartado2.Esclavo";

	/**
	 * Main del programa
	 * @param args Parámetros que se le deben pasar (2 números enteros)
	 */
	public static void main(String[] args) {
		ProcessBuilder pb = new ProcessBuilder(COMANDO.split(" "));
		
		int numero1 = 1;
		int numero2 = 0;
		boolean flag = true;
		
		// Los parámetros tienen que ser 2 o más
		if (args.length > 1) {
			
			// Compruebo que los parámetros son números
			try {
				numero1 = Integer.parseInt(args[0]);
				numero2 = Integer.parseInt(args[1]);	
			} catch(Exception e) {
				flag = false;
				System.out.println("Los parámetros introducidos no son números. Vuelve a intentarlo.");
			}
		}
		
		// Compruebo que el primer número es menor que el segundo
		if (flag && numero1 < numero2) {
			
			try {
				Process esclavo = pb.start();
				
				OutputStream os = esclavo.getOutputStream();
	        	BufferedWriter escritor = new BufferedWriter(new OutputStreamWriter(os));

	        	InputStream is = esclavo.getInputStream();
	        	BufferedReader lector = new BufferedReader(new InputStreamReader(is));

	        	InputStream es = esclavo.getErrorStream();
	        	BufferedReader lectorErrores = new BufferedReader(new InputStreamReader(es));
	        	
	        	generarNumeros(escritor, numero1, numero2);
	        	
	        	String respuesta = lector.readLine();
                
                // Confirma que el proceso esclavo devuelve una respuesta y la muestra por pantalla
                if (respuesta != null) {
                	System.out.println("Suma de números del esclavo: " + respuesta);
                } else {
                	// En caso contrario muestra el error que haya ocurrido en el proceso esclavo
                	String linea = lectorErrores.readLine();
                	while (linea != null) {
                		System.out.println(linea);
                		linea = lectorErrores.readLine();
                	}
                	System.out.println();
                	System.out.println("El proceso esclavo terminó.");
                }
	        	
    			escritor.close();
                lector.close();
                esclavo.waitFor();
	        	
			} catch(Exception e) {
				e.printStackTrace();
			}
		}
		System.out.println("Terminando aplicación...");
	}
	
	/**
	 * Método que genera 1000 números aleatorios entre los que se introducen
	 * @param escritor Escribe al esclavo los números
	 * @param num1 Número menor desde donde empieza el rango del número aleatorio
	 * @param num2 Número mayor donde termina el rango del número aleatorio
	 */
	private static void generarNumeros(BufferedWriter escritor, int num1, int num2) {
		Random random = new Random();
		
		try {
			for(int i = 0; i < 1000; i++) {
				escritor.write(String.valueOf(random.nextInt(num1, num2)));
				escritor.newLine();
			}
			escritor.newLine();
	        escritor.flush();
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
}
