package ejercicio5.filtros;

import ejercicio5.Pelicula;

public class FiltroAnioMaximo extends Filtro {
	private int anio;
	
	public FiltroAnioMaximo(int anio) {
		this.anio = anio;
	}
	@Override
	public boolean cumple(Pelicula p) {
		return p.anioMaximo(anio);
	}

}
