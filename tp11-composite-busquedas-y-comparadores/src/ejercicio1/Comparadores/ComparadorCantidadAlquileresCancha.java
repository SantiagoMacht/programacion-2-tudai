package ejercicio1.Comparadores;
import java.util.Comparator;

import ejercicio1.Socio;

public class ComparadorCantidadAlquileresCancha implements Comparator<Socio>{
	private int cancha;
	
	public ComparadorCantidadAlquileresCancha(int cancha) {
		this.cancha = cancha;
	}
	@Override
	public int compare(Socio o1, Socio o2) {
		return o1.getCantidadAlquileresCancha(cancha) - o2.getCantidadAlquileresCancha(cancha);
	}

}
