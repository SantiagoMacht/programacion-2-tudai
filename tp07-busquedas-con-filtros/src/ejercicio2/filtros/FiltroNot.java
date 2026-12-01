package ejercicio2.filtros;

import ejercicio2.Documento;

public class FiltroNot extends Filtro {
	Filtro f1;
	
	public FiltroNot(Filtro f1) {
		this.f1 = f1;
	}

	@Override
	public boolean cumple(Documento documento) {
		return !f1.cumple(documento);
	}
	
}
