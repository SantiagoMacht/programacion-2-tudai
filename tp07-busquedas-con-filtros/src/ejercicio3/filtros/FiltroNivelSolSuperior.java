package ejercicio3.filtros;

import ejercicio3.Planta;

public class FiltroNivelSolSuperior extends Filtro{
	private int nivelMinimo;
	
	public FiltroNivelSolSuperior(int nivel) {
		this.nivelMinimo = nivel;
	}

	@Override
	public boolean cumple(Planta planta) {
		return planta.esNivelSolSuperior(nivelMinimo);
	}
	
}
