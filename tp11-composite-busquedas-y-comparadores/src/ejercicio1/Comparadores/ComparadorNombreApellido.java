package ejercicio1.Comparadores;
import java.util.Comparator;
import ejercicio1.Socio;
public class ComparadorNombreApellido implements Comparator<Socio> {

	@Override
	public int compare(Socio socio1, Socio socio2) {
		int resultado = socio1.getNombre().compareTo(socio2.getNombre());
		if (resultado == 0) {
			return socio1.getApellido().compareTo(socio2.getApellido());
		}else {
			return resultado;
		}
	}

	

}
