package ejercicio2.filtros;

import ejercicio2.Documento;

public class FiltroAutor extends Filtro {
	private String autor;
	
	public FiltroAutor(String autor) {
		this.autor = autor;
	}

	@Override
	public boolean cumple(Documento documento) {
		return documento.contieneAutor(autor);
		//return documento.contieneAutor(getAutor();)
	}
	
}
