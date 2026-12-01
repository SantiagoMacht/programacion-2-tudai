package ejercicio5;
import java.util.ArrayList;

public class Pelicula {
	private String titulo;
	private String sinopsis;
	private ArrayList<String> generos;
	private String director;
	private ArrayList<String> actores;
	private int anioEstreno;
	private int duracionMinutos;
	private int edadMinima;
	
	public Pelicula(String titulo, String sinopsis, String director, int anioEstreno, int duracionMinutos, int edadMinima) {
		this.titulo = titulo;
		this.sinopsis = sinopsis;
		this.generos = new ArrayList<>();
		this.director = director;
		this.actores = new ArrayList <>();
		this.anioEstreno = anioEstreno;
		this.duracionMinutos = duracionMinutos;
		this.edadMinima = edadMinima;
	}
	
	public boolean tituloContienePalabra(String p) {
		return titulo.contains(p);
	}
	
	public boolean contieneGenero(String g) {
		return generos.contains(g);
	}
	
	public boolean contieneActor(String a) {
		return actores.contains(a);
	}
	
	public boolean contieneDirector(String d) {
		return director.equalsIgnoreCase(d);
	}
	
	public boolean anioMaximo(int a) {
		return anioEstreno <= a;
	}
	
	public boolean duracionMaxima(int d) {
		return duracionMinutos <= d;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getSinopsis() {
		return sinopsis;
	}

	public void setSinopsis(String sinopsis) {
		this.sinopsis = sinopsis;
	}

	public ArrayList<String> getGeneros() {
		return new ArrayList<String>(generos);
	}
	
	public void addGenero(String g) {
		if(!generos.contains(g)) {
			generos.add(g);
		}
	}
	
	public void removeGenero(String g) {
		generos.remove(g);
	}

	public String getDirector() {
		return director;
	}

	public void setDirector(String director) {
		this.director = director;
	}

	public ArrayList<String> getActores() {
		return new ArrayList<String>(actores);
	}
	
	public void addActor(String a) {
		if(!actores.contains(a)) {
			actores.add(a);
		}
	}
	
	public void removeActor(String a) {
		actores.remove(a);
	}

	public int getAnioEstreno() {
		return anioEstreno;
	}

	public void setAnioEstreno(int anioEstreno) {
		this.anioEstreno = anioEstreno;
	}

	public int getDuracionMinutos() {
		return duracionMinutos;
	}

	public void setDuracionMinutos(int duracionMinutos) {
		this.duracionMinutos = duracionMinutos;
	}

	public int getEdadMinima() {
		return edadMinima;
	}

	public void setEdadMinima(int edadMinima) {
		this.edadMinima = edadMinima;
	}
}
