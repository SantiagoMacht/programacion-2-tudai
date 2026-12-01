package ejercicio2.filtros;

import ejercicio2.Documento;

public class FiltroNingunaPalabraClave extends Filtro {

	@Override
	public boolean cumple(Documento documento) {
		return documento.noTienePalabrasClave();
	}

}
