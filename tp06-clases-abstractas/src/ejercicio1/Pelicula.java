package ejercicio1;

public class Pelicula extends Item{
	private String director;
	private int copiasDisponibles;
	
	public Pelicula (String titulo, String director, int copias) {
		super(titulo);
		this.director = director;
		this.copiasDisponibles = copias;
	}
	
	public boolean puedeAlquilar() {
		return this.copiasDisponibles > 0;
	}
	
	public void alquilar() {
		int aux = this.getCopiasDisponibles();
		this.setCopiasDisponibles(aux--);
	}
	
	public void devolver() {
		int aux = this.getCopiasDisponibles();
		this.setCopiasDisponibles(aux++);
	}
	
	public void mostrarInfo() {
		System.out.println("Película: " + this.getTitulo() + ", Director: " + this.getDirector() + ", Copias disponibles: " + this.getCopiasDisponibles());
	}
	public String getDirector() {
		return director;
	}

	public void setDirector(String director) {
		this.director = director;
	}

	public int getCopiasDisponibles() {
		return copiasDisponibles;
	}

	public void setCopiasDisponibles(int copiasDisponibles) {
		this.copiasDisponibles = copiasDisponibles;
	} 
}
