package ejercicio7;

import java.util.ArrayList;

import ejercicio7.Condiciones.Condicion;

public class ComandoIncognita extends Comando {

	public ComandoIncognita(String instruccion, double gastoMah, int tiempo) {
		super(instruccion, gastoMah, tiempo);
		// TODO Auto-generated constructor stub
	}

	@Override
	public ArrayList<String> getInstrucciones() {
		return new ArrayList<>();
	}

	@Override
	public int getCantTarjetas() {
		return 0;
	}

	@Override
	public ElementoTarjeta getCopiaRestringida(Condicion cc) {
		return null;
	}
	
	
	
	

}
