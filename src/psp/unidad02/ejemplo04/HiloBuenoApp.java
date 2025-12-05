package psp.unidad02.ejemplo04;

public class HiloBuenoApp {

  private static final int VUELTAS = 5000;

  public static void main(String[] args) {
    // Creamos el contador compartido
    ContadorCompartidoBueno contador = new ContadorCompartidoBueno(0);
    
    // Creamos los dos hilos con el contador y las vueltas indicadas
    HiloContador hilo1 = new HiloContador(contador, VUELTAS);
    HiloContador hilo2 = new HiloContador(contador, VUELTAS);
    
    // Lanzamos los dos hilos
    hilo1.start();
    hilo2.start();
    
    // Esperamos que terminen
    try {
      hilo1.join();
      hilo2.join();
    } catch (InterruptedException e) {}
    
    // Obtenemos el contador
    int i = contador.nextValue();
    // Debe ser igual a VUELTAS * 2
    System.out.println("El contador vale " + i);
    System.out.println("Debia valer " + 2 * VUELTAS);
  }

}
