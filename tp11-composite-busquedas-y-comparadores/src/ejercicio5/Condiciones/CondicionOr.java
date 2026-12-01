package ejercicio5.Condiciones;

import ejercicio5.Figurita;

public class CondicionOr extends Condicion {
	Condicion c1;
	Condicion c2;
	
	public CondicionOr(Condicion c1, Condicion c2) {
		this.c1 = c1;
		this.c2 = c2;
	}
	@Override
	public boolean cumple(Figurita ff) {
		return c1.cumple(ff) || c2.cumple(ff);
	}

}
