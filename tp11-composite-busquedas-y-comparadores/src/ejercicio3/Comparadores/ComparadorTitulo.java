package ejercicio3.Comparadores;
import java.util.Comparator;
import ejercicio3.ElementoNoticia;

public class ComparadorTitulo implements Comparator<ElementoNoticia>  {

	@Override
	public int compare(ElementoNoticia o1, ElementoNoticia o2) {
		return o1.getTitulo().compareTo(o2.getTitulo());
	}

}
