package ejercicio5.Condiciones;

import ejercicio5.Figurita;

public class CondicionPrecioMaximo extends Condicion {
	private double precioMaximo;
	
	public CondicionPrecioMaximo(int precio) {
		this.precioMaximo = precio;
	}
	@Override
	public boolean cumple(Figurita ff) {
		return ff.getPrecio() <= precioMaximo;
	}

}
