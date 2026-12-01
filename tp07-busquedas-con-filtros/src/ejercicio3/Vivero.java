package ejercicio3;
import java.util.ArrayList;
import ejercicio3.filtros.Filtro;

public class Vivero {
	private ArrayList<Planta> plantas;
	
	public Vivero() {
		this.plantas = new ArrayList<>();
	}
	
	public ArrayList<Planta> buscarFichas(Filtro f){
		ArrayList<Planta> resultado = new ArrayList<>();
		for(int i = 0; i < plantas.size(); i++) {
			Planta p = plantas.get(i);
			if(f.cumple(p)) {
				resultado.add(p);
			}
		}
		return resultado;
	}
}
