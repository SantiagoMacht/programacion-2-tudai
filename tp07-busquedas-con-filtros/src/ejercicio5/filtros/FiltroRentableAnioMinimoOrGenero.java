package ejercicio5.filtros;

import ejercicio5.Pelicula;

public class FiltroRentableAnioMinimoOrGenero extends Filtro {
	private int anio;
	private FiltroOr generos;
	
	public FiltroRentableAnioMinimoOrGenero(int anio, FiltroOr generos) {
		this.anio = anio;
		this.generos = generos;
	}
	@Override
	public boolean cumple(Pelicula p) {
		return p.anioMaximo(anio) && generos.cumple(p);
	}

}
