package ejercicio5;

import java.util.ArrayList;

import ejercicio5.Condiciones.Condicion;

public abstract class ElementoFigurita {
	private String nombre;
	
	public ElementoFigurita(String nombre) {
		this.setNombre(nombre);
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public abstract double getPrecio();
	public abstract ArrayList<Figurita> buscar(Condicion c);
	
	
}
