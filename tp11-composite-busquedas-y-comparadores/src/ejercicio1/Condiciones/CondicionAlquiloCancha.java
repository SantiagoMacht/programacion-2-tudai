package ejercicio1.Condiciones;

import ejercicio1.Socio;

public class CondicionAlquiloCancha extends Condicion {
	private int cancha;
	
	public CondicionAlquiloCancha(int cancha) {
		this.cancha = cancha;
	}
	@Override
	public boolean cumple(Socio s) {
		return s.alquiloCancha(cancha);
	}

}
