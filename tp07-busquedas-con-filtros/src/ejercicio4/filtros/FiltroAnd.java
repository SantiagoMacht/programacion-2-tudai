package ejercicio4.filtros;

import ejercicio4.Ficha;

public class FiltroAnd extends Filtro {
	Filtro f1, f2;
	
	public FiltroAnd(Filtro f1, Filtro f2) {
		this.f1 = f1;
		this.f2 = f2;
	}
	@Override
	public boolean cumple(Ficha f) {
		return f1.cumple(f) && f2.cumple(f);
	}

}
