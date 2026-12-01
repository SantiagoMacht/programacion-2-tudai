package ejercicio5.filtros;

import ejercicio5.Pelicula;

public class FiltroGenero extends Filtro {
	private String genero;
	
	public FiltroGenero(String genero) {
		this.genero = genero;
	}
	@Override
	public boolean cumple(Pelicula p) {
		return p.contieneGenero(genero);
	}

}
