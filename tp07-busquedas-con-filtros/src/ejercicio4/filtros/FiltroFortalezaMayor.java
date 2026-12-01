package ejercicio4.filtros;

import ejercicio4.Ficha;

public class FiltroFortalezaMayor extends Filtro {
	private int fortalezaMinima;
	
	public FiltroFortalezaMayor(int fortaleza) {
		this.fortalezaMinima = fortaleza;
	}
	@Override
	public boolean cumple(Ficha f) {
		return f.getFortaleza() > fortalezaMinima;
	}

}
