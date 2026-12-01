package ejercicio1;

public abstract class Item {
	private String titulo;
	
	public Item (String titulo) {
		this.titulo = titulo;
	}
	
	public abstract void mostrarInfo();
	
	public abstract boolean puedeAlquilar();
	
	public abstract void alquilar();
	
	public abstract void devolver();

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
}
