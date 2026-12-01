package ejercicio3.filtros;

import ejercicio3.Planta;

public class FiltroNivelRiegoSuperior extends Filtro {
	private int nivelMinimo;
	
	public FiltroNivelRiegoSuperior(int nivelMinimo) {
		this.nivelMinimo = nivelMinimo;
	}

	@Override
	public boolean cumple(Planta planta) {
		return planta.esNivelRiegoSuperior(nivelMinimo);
	}

}
