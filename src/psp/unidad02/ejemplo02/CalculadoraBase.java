package psp.unidad02.ejemplo02;

/**
 * Calculadora para operaciones repetitivas sobre un grupo de números más o menos largo
 */
public abstract class CalculadoraBase {
  
  // Resultado del calculo
  protected double resultado;
  
  /**
   * Constructor de la calculadora
   * Inicializa el resultado a cero
   * Clases hijas pueden redefinirla para otro resultado inicial
   */
  protected CalculadoraBase() {
    this.resultado = 0;
  }
  
  /**
   * Obtiene el resultado actual
   * @return Resultado actual
   */
  public double getResultado() {
    return resultado;
  }
  
  /**
   * Añade un nuevo dato al calculo
   * @param dato Nuevo dato a añadir al calculo
   */
  public abstract void nuevoDato(double dato); 

}
