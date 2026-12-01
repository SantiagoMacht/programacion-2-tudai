package ejercicio5.Condiciones;

import ejercicio5.Figurita;

public class CondicionNot extends Condicion {
	Condicion cc;
	
	public CondicionNot (Condicion cc) {
		this.cc = cc;
	}
	@Override
	public boolean cumple(Figurita ff) {
		return !cc.cumple(ff);
	}

}
