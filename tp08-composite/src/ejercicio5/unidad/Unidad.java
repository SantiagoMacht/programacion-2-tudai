package ejercicio5;

import java.util.ArrayList;

public abstract class Unidad extends ElementoExamen {
	protected ArrayList<ElementoExamen> elementos;
	
	public Unidad() {
		this.elementos = new ArrayList<>();
	}
	
	public void addElemento(ElementoExamen e) {
		elementos.add(e);
	}

	@Override
	public abstract int getPuntaje();

	@Override
	public abstract int getTiempoEstimado();

	@Override
	public ArrayList<String> getConceptos() {
		ArrayList<String> resultado = new ArrayList<>();
		for(int i = 0; i < elementos.size(); i++) {
			ArrayList<String> resParcial = elementos.get(i).getConceptos();
			for(int f = 0; f < resParcial.size(); f++) {
				if(!resultado.contains(resParcial.get(f))){
					resultado.add(resParcial.get(f));
				}
			}
		}
		return resultado;
	}

}
