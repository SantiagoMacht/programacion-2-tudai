package ejercicio1.Condiciones;

import ejercicio1.Socio;

public class CondicionOr extends Condicion {
	private Condicion c1;
	private Condicion c2;
	
	public CondicionOr(Condicion c1, Condicion c2) {
		this.c1 = c1;
		this.c2 = c2;
	}
	
	@Override
	public boolean cumple(Socio s) {
		return c1.cumple(s) || c2.cumple(s);
	}

}
