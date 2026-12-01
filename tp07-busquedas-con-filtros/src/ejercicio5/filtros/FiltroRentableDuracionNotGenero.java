package ejercicio5.filtros;

import ejercicio5.Pelicula;

public class FiltroRentableDuracionNotGenero extends Filtro{
	private int duracion;
	private String generoNot;
	
	public FiltroRentableDuracionNotGenero(int duracion, String genero) {
		this.duracion = duracion;
		this.generoNot = genero;
	}
	@Override
	public boolean cumple(Pelicula p) {
		return p.duracionMaxima(duracion) && !p.contieneGenero(generoNot);  
	}
	
}
