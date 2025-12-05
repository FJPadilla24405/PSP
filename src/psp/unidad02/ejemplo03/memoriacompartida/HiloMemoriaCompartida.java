package psp.unidad02.ejemplo03.memoriacompartida;

import java.util.Random;

public class HiloMemoriaCompartida extends Thread {

  private static final long TIEMPO_MAXIMO_ESPERA = 3000;

  private ContadorCompartido objeto;
  
  public HiloMemoriaCompartida(ContadorCompartido objeto) {
    this.objeto = objeto;
  }

  @Override
  public void run() {
    // Objeto para objener numeros aleatorios
    Random random = new Random();
    
    // Ahora el ciclo en lugar de usar la variable primitiva usa el objeto compartido
    int i = objeto.getContador();
    while (i < 100) {
      try {
        Thread.sleep(random.nextLong(TIEMPO_MAXIMO_ESPERA));
      } catch (InterruptedException e) {
        // Termina
        return;
      }
      System.out.println("Hilo: " + this.getName() + ". Valor: " + i);
      // Incrementamos el contador compartido
      objeto.incrementaContador();
      // Y obtenemos el nuevo valor
      i = objeto.getContador();
    }
  }
  
  
}
