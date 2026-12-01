package ejercicio4;

public class Ficha {
	private String nombre;
	private int fortaleza;
	private int espacioTablero;
	private int poderDestruccion;
	
	public Ficha (String nombre, int fortaleza, int espacioTablero, int poderDestruccion) {
		this.nombre = nombre;
		this.fortaleza = fortaleza;
		this.espacioTablero = espacioTablero;
		this.poderDestruccion = poderDestruccion;
	}

	public int getFortaleza() {
		return fortaleza;
	}

	public int getPoderDestruccion() {
		return poderDestruccion;
	}

	public int getEspacioTablero() {
		return espacioTablero;
	}
	
	
	
	
}
