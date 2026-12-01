package ejercicio2.filtros;

import ejercicio2.Documento;

public class FiltroPalabraClave extends Filtro {
	private String palabra;
	
	public FiltroPalabraClave(String palabra) {
		this.palabra = palabra;
	}
	
	@Override
	public boolean cumple(Documento documento) {
		return documento.contienePalabraClave(palabra);
	}

}
