package psp.unidad02.ejemplo02;

public class CalculaMediaAppSinHilo {

  public static void main(String[] args) {
    
    // Datos sobre los que vamos a calcular la media
    double[] datos = {1.0, 2.1, 3.2, 4.3, 5.4, 6.5, 7.6, 8.7, 9.8};
    
    // Creamos el objeto calculadora
    CalculadoraMedia calculadoraMedia = new CalculadoraMedia();

    // Añadimos todos los datos del array
    for (double dato: datos) {
      calculadoraMedia.nuevoDato(dato);
    }
    // Obtenemos el resultado
    System.out.println("La media vale: " + calculadoraMedia.getResultado());
  }

}
