package tri1.ud1.tarea106.apartado3;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class GeneradorModificado {
	private static final String[] CONTENIDO = {"Patata","Tomate","Zanahoria","Chukustruskis","Don Popper","4"};

	public static void main(String[] args) {
		String titulo = "default.txt";
		
		if(args.length > 0) {
			titulo = args[0];
		}
		
		writeFile(CONTENIDO, titulo);
	}
	
	private static void writeFile(String[] array, String archivoCSV) {
		
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivoCSV))) {
			
			for (String linea : array) {	
				writer.write(linea+"\n");
			}
			writer.close();
			
		} catch (Exception e) {e.printStackTrace();};
		
		System.out.println("Archivo escrito correctamente");
			
	}

}
