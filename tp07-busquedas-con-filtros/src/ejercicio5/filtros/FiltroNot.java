package ejercicio5.filtros;

import ejercicio5.Pelicula;

public class FiltroNot extends Filtro {
	Filtro f1;
	
	public FiltroNot(Filtro f1) {
		this.f1 = f1;
	}

	@Override
	public boolean cumple(Pelicula p) {
		return !f1.cumple(p);
	}
	
	
}
