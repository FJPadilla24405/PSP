package tri1.ud1.tarea106.apartado2;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class GeneraArchivo {
	private static final String[] CONTENIDO = {"Manzana","Platano","Pera","Saracatunga","Don Pepo","5"};
	private static final String TITULO = "apartado2.txt";

	public static void main(String[] args) {
		
		writeFile(CONTENIDO, TITULO);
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
