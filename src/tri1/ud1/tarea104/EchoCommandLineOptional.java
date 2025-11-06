package tri1.ud1.tarea104;

public class EchoCommandLineOptional {

	public static void main(String[] args) {
		
		//Condicional que introduce forzosamente parámetros si no se han introducido
		if (args.length < 1) {
			args = new String[] {"parametro1", "parametro2"};
		} else if (args.length == 1) {
			args = new String[] {args[0], "parametro2"};
		}
		
		EchoCommandLine.mostrarParametros(args);

	}

}
