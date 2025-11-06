package tri1.ud1.tarea106.apartado3;

import java.io.IOException;

public class LlamaGeneradorModificado {
	private static final String COMANDO = "java -jar GeneradorModificado.jar";

	public static void main(String[] args) {
		
		ProcessBuilder pb = new ProcessBuilder(COMANDO.split(" "));
		
		try {
			Process p1 = pb.command((COMANDO + " prueba1.txt").split(" ")).start();
			p1.waitFor();
			Process p2 = pb.command((COMANDO + " prueba2.txt").split(" ")).start();
			p2.waitFor();
			Process p3 = pb.command(COMANDO.split(" ")).start();
			p3.waitFor();
		} catch (IOException | InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
