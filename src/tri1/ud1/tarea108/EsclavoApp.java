package tri1.ud1.tarea108;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Random;

/**
 * Clase esclavo que calcula una estimación del numero pi con el método montecarlo
 * @author Padilla
 */
public class EsclavoApp {

  public static void main(String[] args) {
    // Obtenemos el reader
    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    
    double pi = 0;
    
    String linea;
    try {
      while (!(linea = reader.readLine()).isEmpty()) {
    	  // Lee el total de puntos del proceso maestro
    	  double totalPuntos = Integer.parseInt(linea);
          double puntosCirculo = simular(totalPuntos);
          pi = 4 * (puntosCirculo / totalPuntos);
      }
    } catch (Exception e) {e.printStackTrace();}
    
    // Devuelve una estimación de pi
    System.out.println(pi);
  }
  
  /**
   * Metodo que simula poner puntos en coordenadas dentro de un cuadrado
   * @param totalPuntos Total de puntos
   * @return Los puntos que estan dentro del area de un circulo dentro del cuadrado
   */
  private static double simular(double totalPuntos) {
	  Random random = new Random();
	  double puntosCirculo = 0;
	  
	  for(int i = 0; i < totalPuntos; i++) {
		  double x = random.nextDouble(-1, 1);
		  double y = random.nextDouble(-1, 1);
		  
		  if ((Math.pow(x, 2) + Math.pow(y, 2)) <= 1) {
			  puntosCirculo++;
		  }
	  }
	  
	  return puntosCirculo;
	  
  }

}
