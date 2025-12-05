package psp.unidad02.ejemplo04;

public class ContadorCompartidoBueno implements Contador {

  private int contador;
  
  public ContadorCompartidoBueno(int contadorInicial) {
    this.contador = contadorInicial;
  }
  
  public synchronized int nextValue() {
    return this.contador++;
  }

}
