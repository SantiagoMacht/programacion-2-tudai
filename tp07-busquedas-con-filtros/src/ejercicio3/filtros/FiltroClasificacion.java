package ejercicio3.filtros;

import ejercicio3.Planta;

public class FiltroClasificacion extends Filtro {
	private String clasificacion;
	
	public FiltroClasificacion(String clasi) {
		this.clasificacion = clasi;
	}

	@Override
	public boolean cumple(Planta planta) {
		return planta.tieneClasificacion(clasificacion);
	}
	
	
}
