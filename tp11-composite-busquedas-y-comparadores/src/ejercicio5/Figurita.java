package ejercicio5;

import java.util.ArrayList;

import ejercicio5.Condiciones.Condicion;

public class Figurita extends ElementoFigurita implements Comparable<Figurita>{
	private String album;
	private int numero;
	private double precio;
	
	public Figurita(String nombre, String album, int numero, double precio) {
		super(nombre);
		this.album = album;
		this.numero = numero;
		this.precio = precio;
	}
	
	@Override
	public double getPrecio() {
		return precio;
	}

	@Override
	public ArrayList<Figurita> buscar(Condicion c) {
		ArrayList<Figurita> resultado = new ArrayList<>();
		if(c.cumple(this)) {
			resultado.add(this);
		}
		return resultado;
	}

	public String getAlbum() {
		return album;
	}

	public void setAlbum(String album) {
		this.album = album;
	}

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	@Override
	public int compareTo(Figurita o) {
		int resultado = Double.compare(this.getPrecio(), o.getPrecio());
		if(resultado == 0) {
			return this.getNombre().compareTo(o.getNombre());
		}
		return resultado;
	}
	
}
