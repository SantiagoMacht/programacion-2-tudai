package ejercicio5.Calculadores;

import ejercicio5.FiguritaLimitada;

public class CalculadorPrecioFijo extends Calculador {
	private double precioFijo; 
	
	public CalculadorPrecioFijo(double precio) {
		this.precioFijo = precio;
	}
	@Override
	public double CalcularPrecio(FiguritaLimitada ff) {
		return precioFijo;
	}

}
