package ejercicio4.filtros;

import ejercicio4.Ficha;

public class FiltroOcupaLugarMayor extends Filtro {
	private int lugaresMinimo;
	
	public FiltroOcupaLugarMayor (int lugaresMinimo) {
		this.lugaresMinimo = lugaresMinimo;
	}
	@Override
	public boolean cumple(Ficha f) {
		return f.getEspacioTablero() > lugaresMinimo;
	}

}
