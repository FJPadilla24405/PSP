package tri1.ud1.tarea106.apartado4;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class MaestroSumador {
	private static final String COMANDO = "java -jar sumador.jar";

	public static void main(String[] args) {
		
		ProcessBuilder pb = new ProcessBuilder(COMANDO.split(" "));
		File entrada = new File("entrada.txt");
		
		try (FileWriter writer = new FileWriter(entrada)){
			
			writer.write("12\n8");
			
		} catch (Exception e) {

			e.printStackTrace();
		}
		
		File salida = new File("salida.txt");
		
		pb.redirectInput(entrada);
        pb.redirectOutput(salida);
		
		try {
			Process p1 = pb.start();
			
			p1.waitFor();
			
		} catch (IOException | InterruptedException e) {

			e.printStackTrace();
		}

	}

}
