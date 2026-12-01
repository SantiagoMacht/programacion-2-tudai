package ejercicio1.Condiciones;

import ejercicio1.Socio;

public class CondicionNot extends Condicion {
	private Condicion c1;
	
	public CondicionNot(Condicion c1) {
		this.c1 = c1;
	}
	@Override
	public boolean cumple(Socio s) {
		return !c1.cumple(s);
	}

}
