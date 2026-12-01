package ejercicio3.filtros;

import ejercicio3.Planta;

public class FiltroNombreCientificoContiene extends Filtro {
	private String palabra;
	
	public FiltroNombreCientificoContiene(String palabra) {
		this.palabra = palabra;
	}
	
	@Override
	public boolean cumple(Planta planta) {
		return planta.tieneNombreCientificoContienePalabra(palabra);
	}

}
