package tri1.ud3.tarea202;

import java.util.ArrayList;
import java.util.List;

public class ListaCompartida {
	private static List<Long> listaCompartida = new ArrayList<Long>(); 
	
	public static long getPrimo(int index) {
		return listaCompartida.get(index);
	}
	
	public static int getIndex(long primo) {
		return listaCompartida.indexOf(primo);
	}
	
	public static List<Long> getLista() {
		return listaCompartida;
	}
	
	public static int getSize() {
		return listaCompartida.size();
	}
	
	public static void ordenar() {
		listaCompartida.sort(null);
	}
	
	public synchronized static void addPrimo(long primo) {
		listaCompartida.add(primo);
	}
}
