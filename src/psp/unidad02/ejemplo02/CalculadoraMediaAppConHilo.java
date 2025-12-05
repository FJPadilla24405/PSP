package psp.unidad02.ejemplo02;

public class CalculadoraMediaAppConHilo {

  public static void main(String[] args) {
    // Datos sobre los que vamos a calcular la media
    double[] datos = {1.0, 2.1, 3.2, 4.3, 5.4, 6.5, 7.6, 8.7, 9.8};
    
    // Creamos el objeto calculadora con hilo
    CalculadoraMediaConHilo calculadoraMedia = new CalculadoraMediaConHilo(datos);

    // Lanzamos el calculo
    // Creamos un objeto Thread con el objeto recien creado
    Thread hilo = new Thread(calculadoraMedia);
    // Iniciamos el hilo
    hilo.start();
    
    // Esperamos a que acabe el hilo (luego veremos esto en mas detalle)
    try {
      hilo.join();
    } catch (InterruptedException e) {
      System.err.println("Hilo interrumpido");
    }
    
    // Obtenemos el resultado
    System.out.println("La media vale: " + calculadoraMedia.getResultado());
  }

}
