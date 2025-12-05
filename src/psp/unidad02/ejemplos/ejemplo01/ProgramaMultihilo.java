package psp.unidad02.ejemplos.ejemplo01;

public class ProgramaMultihilo {

  public static void main(String[] args) {
    MiHilo hilo1 = new MiHilo("Hilo primero");
    MiHilo hilo2 = new MiHilo("Segundo hilo");

    // Iniciamos ambos hilos
    hilo1.start();
    hilo2.start();
  }
}
