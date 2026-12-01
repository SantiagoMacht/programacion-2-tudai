package ejercicio1;

import java.util.ArrayList;

public class Enfermedad {
	
	private String nombre;
	private ArrayList<String> estadosPatologicos;
	
	public Enfermedad(String nombre) {
		this.setNombre(nombre);
	}
	
	public boolean meSirve(ProductoQuimico prod) {
		for(int i = 0; i < estadosPatologicos.size(); i++) {
			if(!prod.trata(estadosPatologicos.get(i))) {
				return false;
			}
		}
		return true;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	

}
