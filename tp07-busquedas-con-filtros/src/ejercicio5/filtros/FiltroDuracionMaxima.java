package ejercicio5.filtros;

import ejercicio5.Pelicula;

public class FiltroDuracionMaxima extends Filtro {
	private int duracionMaxima;
	
	public FiltroDuracionMaxima(int duracion) {
		this.duracionMaxima = duracion;
	}
	@Override
	public boolean cumple(Pelicula p) {
		return p.duracionMaxima(duracionMaxima);
	}

}
