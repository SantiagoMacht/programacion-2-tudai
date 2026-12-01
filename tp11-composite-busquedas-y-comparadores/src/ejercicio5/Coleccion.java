package ejercicio5;

import java.util.ArrayList;
import java.util.Collections;

import ejercicio5.Condiciones.Condicion;

public class Coleccion extends ElementoFigurita {
	private int descuento;
	private ArrayList<ElementoFigurita> elementos;
	
	public Coleccion(String nombre, int descuento) {
		super(nombre);
		this.elementos = new ArrayList<>();
		this.descuento = descuento;
	}

	@Override
	public double getPrecio() {
		double total = 0;
		for(int i = 0; i < elementos.size(); i++) {
			total += elementos.get(i).getPrecio();
		}
		return total - total*descuento/100;
	}

	@Override
	public ArrayList<Figurita> buscar(Condicion c) {
		ArrayList<Figurita> resultado = new ArrayList<>();
		for(int i = 0; i < elementos.size(); i ++) {
			resultado.addAll(elementos.get(i).buscar(c));
		}
		Collections.sort(resultado);
		return resultado;
	}

}
