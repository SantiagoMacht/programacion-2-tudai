package ejercicio5.filtros;

import ejercicio5.Pelicula;

public class FiltroActor extends Filtro {
	private String actor;
	
	public FiltroActor(String actor) {
		this.actor = actor;
	}
	@Override
	public boolean cumple(Pelicula p) {
		return p.contieneActor(actor);
	}

}
