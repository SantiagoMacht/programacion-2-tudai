package ejercicio2;

import java.util.ArrayList;

public class ComboPostal extends Envio {
	ArrayList<Envio> elementos;
	
	public ComboPostal () { 
		super();
		this.elementos=new ArrayList<>();
	}
	@Override
	public double getPeso() {
		double peso= 0.0;
		for(int i = 0; i < elementos.size(); i++) {
			peso += elementos.get(i).getPeso();
		}
		return peso;
	}

	@Override
	public String getDestino() {
		if (!elementos.isEmpty()) {
			return elementos.get(0).getDestino();
		}
		return null;
	}
}
