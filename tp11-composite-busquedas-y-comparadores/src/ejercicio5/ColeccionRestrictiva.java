package ejercicio5;

import java.util.ArrayList;

import ejercicio5.Condiciones.Condicion;

public class ColeccionRestrictiva extends Coleccion {

	public ColeccionRestrictiva(String nombre, int descuento) {
		super(nombre, descuento);
		// TODO Auto-generated constructor stub
	}

	@Override
	public ArrayList<Figurita> buscar(Condicion c) {
		return new ArrayList<>();
	}
	
	

}
