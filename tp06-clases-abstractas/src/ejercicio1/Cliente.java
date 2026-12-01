package ejercicio1;

import java.util.ArrayList;

public class Cliente {
	private String nombre;
	private ArrayList<Alquiler> alquileres;
	
	public Cliente (String nombre) {
		this.nombre = nombre;
		this.alquileres = new ArrayList<>();
	}
	
	public ArrayList<Alquiler> getAlquileres(){
		ArrayList<Alquiler> aux = new ArrayList<Alquiler>();
		aux.addAll(alquileres);
		return aux;
	} 

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
}
