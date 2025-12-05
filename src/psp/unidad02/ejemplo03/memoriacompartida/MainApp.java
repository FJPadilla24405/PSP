package psp.unidad02.ejemplo03.memoriacompartida;
public class MainApp {

  public static void main(String[] args) {
    
    // Creamos el objeto compartido
    ContadorCompartido objeto = new ContadorCompartido(0);
    
    // Crea los hilos
    // A ambos se les pasa el mismo objeto
    HiloMemoriaCompartida hilo1 = new HiloMemoriaCompartida(objeto);
    HiloMemoriaCompartida hilo2 = new HiloMemoriaCompartida(objeto);
    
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
