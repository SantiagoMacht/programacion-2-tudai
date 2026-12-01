package ejercicio2.filtros;
import ejercicio2.Documento;

public class FiltroContienePalabraTitulo extends Filtro{
	private String palabra;
	
	public FiltroContienePalabraTitulo (String palabra) {
		this.palabra = palabra;
	}

	@Override
	public boolean cumple(Documento documento) {
		return documento.getTitulo().toLowerCase().contains(palabra.toLowerCase());
	}
	
	
	
}
