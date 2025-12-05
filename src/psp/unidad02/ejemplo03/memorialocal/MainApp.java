package psp.unidad02.ejemplo03.memorialocal;

public class MainApp {

  public static void main(String[] args) {
    
    // Crea los hilos
    HiloMemoriaLocal hilo1 = new HiloMemoriaLocal();
    HiloMemoriaLocal hilo2 = new HiloMemoriaLocal();
    
    
    // Inicia los hilos
    hilo1.start();
    hilo2.start();
    
    // Espera que acaben
    try {
      hilo1.join();
      hilo2.join();
    } catch (InterruptedException e) {
    }
  }

}
