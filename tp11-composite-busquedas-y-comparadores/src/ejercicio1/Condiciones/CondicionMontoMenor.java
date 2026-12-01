package ejercicio1.Condiciones;

import ejercicio1.Socio;

public class CondicionMontoMenor extends Condicion {
	private int monto;
	
	public CondicionMontoMenor(int monto) {
		this.monto = monto;
	}
	@Override
	public boolean cumple(Socio s) {
		return s.alquiloMontoMenor(monto);
	}

}
