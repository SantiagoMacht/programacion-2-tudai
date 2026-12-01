package ejercicio3.Condiciones;

import ejercicio3.Noticia;

public class CondicionNot extends Condicion {
	private Condicion c1;
	
	public CondicionNot(Condicion c1) {
		this.c1 = c1;
	}
	@Override
	public boolean cumple(Noticia n) {
		return !c1.cumple(n);
	}

}
