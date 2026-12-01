package ejercicio2.filtros;
import ejercicio2.Documento;

public class FiltroContenidoContienePalabra extends Filtro {
	private String palabra;
	
	public FiltroContenidoContienePalabra(String palabra) {
		this.palabra = palabra;
	}

	@Override
	public boolean cumple(Documento documento) {
		return documento.contenidoContienePalabra(palabra);
	}
	
	
}
