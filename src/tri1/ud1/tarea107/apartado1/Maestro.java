package tri1.ud1.tarea107.apartado1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.Scanner;

/**
 * Aplicación maestro que inicia un proceso esclavo al cual le mandará texto introducido por pantalla
 * @author Padilla
 */
public class Maestro {
	/**
	 * Variable constante con el comando que queremos que se ejecute
	 */
	private static final String COMANDO = "java -cp ./bin tri1.ud1.tarea107.apartado1.Esclavo";

	/**
	 * Main del Maestro
	 * @param args Posibles parámetros
	 */
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String entrada = "";
		ProcessBuilder pb = new ProcessBuilder(COMANDO.split(" "));
		
		try {
			
			Process esclavo = pb.start();
		
			OutputStream os = esclavo.getOutputStream();
        	BufferedWriter escritor = new BufferedWriter(new OutputStreamWriter(os));

        	InputStream is = esclavo.getInputStream();
        	BufferedReader lector = new BufferedReader(new InputStreamReader(is));

        	InputStream es = esclavo.getErrorStream();
        	BufferedReader lectorErrores = new BufferedReader(new InputStreamReader(es));
        	
        	// Pide datos hasta que no se introduzca nada
        	do {		
        		System.out.print("Introduce texto (vacío para salir): ");
        		entrada = sc.nextLine();
        		
        		if (!entrada.equals("")) {
        			// Pasa los datos que introducimos al esclavo
        			escritor.write(entrada);
                    escritor.newLine();
                    escritor.flush();
                    
                    String respuesta = lector.readLine();
                    
                    // Confirma que el proceso esclavo devuelve una respuesta y la muestra por pantalla
                    if (respuesta != null) {
                    	System.out.println("Respuesta del esclavo: " + respuesta);
                    } else {
                    	// En caso contrario muestra el error que haya ocurrido en el proceso esclavo
                    	if(lectorErrores.readLine() != null) {
                    		System.out.println(lectorErrores.readLine());
                    		System.out.println();
                    	}
                    	System.out.println("El proceso esclavo terminó.");
                    }
        			
        		} else {
        			// Cerramos todo y esperamos a que el esclavo termine
        			System.out.println("Terminando aplicación...");
        			escritor.close();
                    lector.close();
                    esclavo.waitFor();
        		}
        		
        	} while (!entrada.equals(""));
        	
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		sc.close();

	}

}
