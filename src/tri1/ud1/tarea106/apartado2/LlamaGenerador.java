package tri1.ud1.tarea106.apartado2;

import java.io.IOException;

public class LlamaGenerador {

	public static void main(String[] args) {
		
		String comando = "java -jar GeneraArchivo.jar";
		ProcessBuilder pb = new ProcessBuilder(comando.split(" "));
		try {
			pb.start();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
