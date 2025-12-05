package psp.unidad02.ejemplo04;

public class ContadorCompartidoMalo implements Contador {
  
  private int contador;
  
  public ContadorCompartidoMalo(int contadorInicial) {
    this.contador = contadorInicial;
  }
  
  public int nextValue() {
    return this.contador++;
  }
}
