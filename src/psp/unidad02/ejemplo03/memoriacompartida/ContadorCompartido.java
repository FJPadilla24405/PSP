package psp.unidad02.ejemplo03.memoriacompartida;

public class ContadorCompartido {

  // Valor actual del contador
  private int contador;
  
  // Crea el contador con un valor inicial
  public ContadorCompartido(int contadorInicial) {
    this.contador = contadorInicial;
  }

  /**
   * Obtiene el valor actual del contador
   * @return Valor actual del contador
   */
  public int getContador() {
    return contador;
  }

 
  /**
   * Incrementa en uno el contador
   */
  public void incrementaContador() {
    this.contador++;
  }
  
}
