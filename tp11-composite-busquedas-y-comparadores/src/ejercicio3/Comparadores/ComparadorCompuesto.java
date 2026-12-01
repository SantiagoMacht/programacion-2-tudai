package ejercicio3.Comparadores;
import java.util.Comparator;
import ejercicio3.ElementoNoticia;
public class ComparadorCompuesto implements Comparator<ElementoNoticia> {
	private Comparator<ElementoNoticia> e1, e2;
	
	public ComparadorCompuesto (Comparator<ElementoNoticia> e1, Comparator<ElementoNoticia> e2) {
		this.e1 = e1;
		this.e2 = e2;
	}
	@Override
	public int compare(ElementoNoticia o1, ElementoNoticia o2) {
		int resultado = e1.compare(o1, o2);
		if(resultado == 0) {
			return e2.compare(o1, o2);
		}
		return resultado;
	}

}
