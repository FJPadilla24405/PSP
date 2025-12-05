package psp.unidad02.ejemplo02;

public class CalculadoraMedia extends CalculadoraBase {

  // Añadimos otro dato (la cantidad)
  int cantidad;
  
  public CalculadoraMedia() {
    super();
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

}
