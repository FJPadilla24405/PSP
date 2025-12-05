package tri1.ud3.tarea202;

public class PrimosRunnable implements Runnable{
	
	private long numMenor;
	private long numMayor;
	  
	public PrimosRunnable(long numMenor, long numMayor) {
	  this.numMenor = numMenor;
	  this.numMayor = numMayor;
	}

	@Override
	public void run() {
		buscaPrimos(numMenor, numMayor);
	}
	
	/**
	 * Método que realiza el cálculo de números primos y lo guarda en una lista compartida
	 * @param numInicio
	 * @param numFinal
	 * @param listaCompartida
	 */
	private void buscaPrimos(long numInicio, long numFinal) {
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
				ListaCompartida.addPrimo(i);
			}
		}
	}

}
