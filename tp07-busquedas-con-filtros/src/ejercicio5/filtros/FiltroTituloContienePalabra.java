
package ejercicio5.filtros;

import ejercicio5.Pelicula;

public class FiltroTituloContienePalabra extends Filtro {
	private String palabra;
	
	public FiltroTituloContienePalabra(String palabra) {
		this.palabra = palabra;
	}
	@Override
	public boolean cumple(Pelicula p) {
		return p.tituloContienePalabra(palabra);
	}

}
