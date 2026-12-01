package ejercicio3.Condiciones;

import ejercicio3.Noticia;

public class CondicionTextoLargoSuperior extends Condicion {
	private int largoMinimo;
	
	public CondicionTextoLargoSuperior(int largo) {
		this.largoMinimo = largo;
	}
	@Override
	public boolean cumple(Noticia n) {
		return n.getTexto().length() >= largoMinimo;
	}

}
