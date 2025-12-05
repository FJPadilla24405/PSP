package psp.unidad02.ejemplo04;

public class HiloContador extends Thread {

  private Contador contador;
  private int vueltas;
  
  public HiloContador(Contador contador, int vueltas) {
    this.contador = contador;
    this.vueltas = vueltas;
  }

  @Override
  public void run() {
    // Incrementamos el contador gran cantidad de veces
    for (int i = 0; i < vueltas; i++) {
      contador.nextValue();
    }
  }
  
  
}
