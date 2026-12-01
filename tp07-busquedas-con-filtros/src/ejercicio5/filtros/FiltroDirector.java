package ejercicio5.filtros;

import ejercicio5.Pelicula;

public class FiltroDirector extends Filtro {
	private String director;
	
	public FiltroDirector(String director) {
		this.director = director;
	}
	@Override
	public boolean cumple(Pelicula p) {
		return p.contieneDirector(director);
	}

}
