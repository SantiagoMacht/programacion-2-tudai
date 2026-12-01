package ejercicio1;

import java.util.ArrayList;

public class ProductoQuimico {
	private String nombre;
	private ArrayList<Cultivo> cultivosDesaconsejados;
	private ArrayList<String> estadosPatologicos;
	
	public ProductoQuimico(String nombre) {
		this.nombre = nombre;
		this.cultivosDesaconsejados = new ArrayList<>();
		this.estadosPatologicos = new ArrayList<>();
	}

	public boolean trata(String estadoPat) {
		return this.estadosPatologicos.contains(estadoPat);
	}

	public boolean seDesaconseja(Cultivo cul) {
		return this.cultivosDesaconsejados.contains(cul);
	}
}