package psp.unidad02.ejemplos.ejemplo01;

public class MiHilo extends Thread {

  // Nombre del hilo
  private String nombre;

  public MiHilo(String nombre) {
    this.nombre = nombre;
  }

  @Override
  public void run() {
    // Por 5 veces
    for (int i = 1; i <= 5; i++) {
      // Imprime el nombre del hilo y el número de vuelta
      System.out.println("Hilo " + nombre + " - Contador: " + i);
      try {
        // Dormimos el hilo un tiempo aleatorio entre 0 y 2 segundos 
        Thread.sleep((long)(Math.random() * 2000));
      } catch (InterruptedException e) {
        // Esto es obligatorio porque sleep puede lanzar una excepción si se interrumpe
        // Es difícil que ocurra
        System.out.println("Hilo interrumpido.");
      }
    }
  }
}
