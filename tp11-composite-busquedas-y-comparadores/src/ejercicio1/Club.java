package ejercicio1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import ejercicio1.Condiciones.Condicion;

public class Club {
	private ArrayList<Socio> socios;
	
	public Club(ArrayList<Socio> socios) {
		this.socios = socios;
	}
	
	public void addSocio(Socio s) {
		socios.add(s);
	}
	
	public ArrayList<Socio> buscar(Condicion c) {
		ArrayList<Socio> resultado = new ArrayList<>();
		for(int i = 0; i < socios.size(); i++) {
			Socio s = socios.get(i);
			if(s.cumple(c)) {
				resultado.add(s);
			}
		}
		return resultado;
	}
	
	public ArrayList<Socio> buscarOrdenado(Condicion c, Comparator<Socio> orden){
		ArrayList<Socio> resultado = new ArrayList<>();
		resultado.addAll(this.buscar(c));
		Collections.sort(resultado, orden);
		return resultado;
		
	}
}
