package ejercicio1.Condiciones;

import ejercicio1.Socio;

public class CondicionCuotaImpaga extends Condicion {

	@Override
	public boolean cumple(Socio s) {
		return !s.isCuotaPaga();
	}

}
