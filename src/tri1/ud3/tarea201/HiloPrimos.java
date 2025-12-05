package tri1.ud3.tarea201;

import java.util.List;

/**
 * Clase que actua como hilo para calcular numeros primos en un rango determinado
 * @author Padilla
 */
public class HiloPrimos extends Thread{
	
	private long numMenor;
	private long numMayor;
	private List<Long> listaCompartida;
	  
	public HiloPrimos(long numMenor, long numMayor, List<Long> listaCompartida) {
	  this.numMenor = numMenor;
	  this.numMayor = numMayor;
	  this.listaCompartida = listaCompartida;
	}

	@Override
	public void run() {
		buscaPrimos(numMenor, numMayor, listaCompartida);
	}
	
	/**
	 * Método que realiza el cálculo de números primos y lo guarda en una lista compartida
	 * @param numInicio
	 * @param numFinal
	 * @param listaCompartida
	 */
	private synchronized void buscaPrimos(long numInicio, long numFinal, List<Long> listaCompartida) {
		boolean flag;
		if (numInicio < 2) {
			numInicio = 2;
		}
		for (long i = numInicio; i <= numFinal; i++) {
			flag = true;
			for (long j = 2; j < i; j++) {
				if (i % j == 0) {
					flag = false;
				}
			}
			if (flag) {
				listaCompartida.add(i);
			}
		}
	}

}
