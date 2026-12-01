package ejercicio5.Condiciones;

import ejercicio5.Figurita;

public class CondicionNumero extends Condicion {
	private int numero;
	
	public CondicionNumero(int numero) {
		this.numero = numero;
	}
	@Override
	public boolean cumple(Figurita ff) {
		return ff.getNumero() == numero;
	}

}
