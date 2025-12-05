package psp.unidad02.ejemplo02;

public class CalculadoraMediaConHilo extends CalculadoraBase implements Runnable {

  // Añadimos otro dato (la cantidad)
  int cantidad;
  
  // Datos sobre los que se va a hacer el cálculo
  double[] datos;
  
  public CalculadoraMediaConHilo(double[] datos) {
    super();
    this.datos = datos;
    cantidad = 0;
  }
  
  @Override
  public void nuevoDato(double dato) {
    // Multiplicamos el resultado por la cantidad y obtenemos la suma
    double suma = resultado * cantidad;
    // Sumamos el dato a la suma
    suma += dato;
    // Añadimos un dato más
    cantidad++;
    // Recalculamos el nuevo resultado
    resultado = suma / cantidad;
  }

  @Override
  public void run() {
    
    // Para cada dato en el array añade el dato
    for (double dato: datos) {
      nuevoDato(dato);
    }
    
    // Al terminar en resultado estará el resultado final que se puede obtener mediante getResultado
  }

}
