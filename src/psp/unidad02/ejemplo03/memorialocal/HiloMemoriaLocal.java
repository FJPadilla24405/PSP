package psp.unidad02.ejemplo03.memorialocal;

import java.util.Random;

public class HiloMemoriaLocal extends Thread {

  private static final long TIEMPO_MAXIMO_ESPERA = 2000;
  private static final int VUELTAS = 100;
  
  @Override
  public void run() {
    
    // Objeto para objener numeros aleatorios
    Random random = new Random();
    for (int i = 0; i < VUELTAS; i++) {
      try {
        Thread.sleep(random.nextLong(TIEMPO_MAXIMO_ESPERA));
      } catch (InterruptedException e) {
        // Termina
        return;
      }
      System.out.println("Hilo: " + this.getName() + ". Valor: " + i);
    }
  }
  
  

}
