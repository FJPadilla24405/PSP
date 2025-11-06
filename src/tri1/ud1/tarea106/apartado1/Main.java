 package tri1.ud1.tarea106.apartado1;

import java.io.IOException;

public class Main {

	public static void main(String[] args) {
		
		String comando = "xcopy C:\\Windows\\explorer.exe .\\";
		ProcessBuilder pb = new ProcessBuilder(comando.split(" "));
		try {
			pb.start();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
