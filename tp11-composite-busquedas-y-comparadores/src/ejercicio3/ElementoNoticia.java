package ejercicio3;
import java.util.ArrayList;
import ejercicio3.Condiciones.Condicion;

public abstract class ElementoNoticia {
	private String titulo;
	
	public ElementoNoticia(String titulo) {
		this.titulo = titulo;
	}
	
	public abstract int getCantidadNoticias();
	public abstract ArrayList<String> getLinks();
	public abstract ElementoNoticia getCopia(Condicion c);
	public abstract ArrayList<Noticia> buscar(Condicion c);
	public abstract ArrayList<String> mapear();
	
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
}
