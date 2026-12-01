package ejercicio4.filtros;

import ejercicio4.Ficha;

public class FiltroPoderMayor extends Filtro {
	private int poderMinimo;
	
	public FiltroPoderMayor (int poderMinimo) {
		
	}
	@Override
	public boolean cumple(Ficha f) {
		return f.getPoderDestruccion() > poderMinimo;
	}

}
