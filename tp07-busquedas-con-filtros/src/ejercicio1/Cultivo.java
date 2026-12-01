package ejercicio1;

import java.util.ArrayList;

public class Cultivo {
	private String nombre;
	private ArrayList<Enfermedad> enfermedades;
	
	public Cultivo(String nombre) {
		this.nombre = nombre;
		this.enfermedades = new ArrayList<>();
	}
	
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public ArrayList<Enfermedad> getEnfermedades(){
		return new ArrayList<Enfermedad>(this.enfermedades);
	}
	
	
}
