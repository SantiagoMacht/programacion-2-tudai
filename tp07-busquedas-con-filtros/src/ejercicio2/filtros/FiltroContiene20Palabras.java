package ejercicio2.filtros;

import ejercicio2.Documento;

public class FiltroContiene20Palabras extends Filtro {

	@Override
	public boolean cumple(Documento documento) {
		return documento.contiene20Palabras();
	}

}
