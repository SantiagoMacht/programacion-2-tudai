package ejercicio3.filtros;

import ejercicio3.Planta;

public class FiltroNombreVulgar extends Filtro {
	private String nombreVulgar;
	
	public FiltroNombreVulgar(String nombreVulgar) {
		this.nombreVulgar = nombreVulgar;
	}
	@Override
	public boolean cumple(Planta planta) {
		return planta.tieneNombreVulgar(nombreVulgar);
	}

}
