package ejercicio1.Comparadores;
import java.util.Comparator;

import ejercicio1.Socio;

public class ComparadorCompuesto implements Comparator<Socio> {
	private Comparator<Socio> c1, c2;
	
	public ComparadorCompuesto(Comparator<Socio> c1, Comparator<Socio> c2) {
		this.c1 = c1;
		this.c2 = c2;
	}
	
	@Override
	public int compare(Socio o1, Socio o2) {
		int resultado = c1.compare(o1, o2);
		if(resultado == 0) {
			return c2.compare(o1, o2);
		}
		return resultado;
	}

}
