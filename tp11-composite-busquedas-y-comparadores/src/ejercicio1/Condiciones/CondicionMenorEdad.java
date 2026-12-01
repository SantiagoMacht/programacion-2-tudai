package ejercicio1.Condiciones;

import ejercicio1.Socio;

public class CondicionMenorEdad extends Condicion {
	private int edadMaxima;
	
	public CondicionMenorEdad(int edad) {
		this.edadMaxima = edad;
	}
	@Override
	public boolean cumple(Socio s) {
		return s.getEdad() < edadMaxima;
	}

}
