package ejercicio4;

import java.util.ArrayList;
import ejercicio4.filtros.Filtro;

public class Tablero {
	private int puntajeMinimo;
	private ArrayList<Ficha> fichas;
	
	public Tablero (int puntajeMinimo) {
		this.puntajeMinimo = puntajeMinimo;
		this.fichas = new ArrayList<>();
	}
	
	public ArrayList<Ficha> buscar(Filtro f) {
		ArrayList<Ficha> resultado = new ArrayList<>();
		for(int i = 0; i < fichas.size(); i++) {
			Ficha ficha = fichas.get(i);
			if(f.cumple(ficha)) {
				resultado.add(ficha);
			}
		}
		return resultado;
	}
	
	public double getDificultad() {
		int fortalezas = 0;
		int poderes = 0;
		for(int i = 0; i < fichas.size(); i++) {
			fortalezas += fichas.get(i).getFortaleza();
			poderes += fichas.get(i).getPoderDestruccion();
		}
		if(poderes == 0) {
			return 0;
		}
		return (fortalezas/poderes);
	}
}	
