package ejercicio2.filtros;

import ejercicio2.Documento;

public class FiltroTituloExacto extends Filtro {
	private String titulo;
	
	public FiltroTituloExacto(String titulo) {
		this.titulo = titulo;
	}

	@Override
	public boolean cumple(Documento documento) {
		return documento.getTitulo().equalsIgnoreCase(titulo);
	}
	
	
}
