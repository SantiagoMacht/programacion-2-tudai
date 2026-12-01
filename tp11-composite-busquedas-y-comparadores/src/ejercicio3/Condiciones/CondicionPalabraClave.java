package ejercicio3.Condiciones;

import ejercicio3.Noticia;

public class CondicionPalabraClave extends Condicion {
	private String palabra;
	
	public CondicionPalabraClave(String palabra) {
		this.palabra = palabra;
	}
	@Override
	public boolean cumple(Noticia n) {
		return n.contienePalabraClave(palabra);
	}

}
