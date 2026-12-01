package ejercicio3;

import java.util.ArrayList;

import ejercicio3.Condiciones.Condicion;

public class Noticia extends ElementoNoticia {
	private ArrayList<String> palabrasClave;
	private String introduccion;
	private String texto;
	private String autor;
	private String link;
	
	public Noticia(String titulo, String introduccion, String texto, String autor, String link) {
		super(titulo);
		this.introduccion = introduccion;
		this.texto = texto;
		this.autor = autor;
		this.link = link;
		this.palabrasClave = new ArrayList<>();
	}
	
	public void addPalabraClave(String palabra) {
		if (!palabrasClave.contains(palabra)) {
			palabrasClave.add(palabra);
		}
	}
	
	@Override
	public ArrayList<String> mapear() {
		// TODO Auto-generated method stub
		return null;
	}
	
	public ArrayList<String> getPalabrasClave(){
		return new ArrayList<String>(palabrasClave);
	}
	
	public boolean contienePalabraClave(String palabra) {
		for(int i = 0; i<palabrasClave.size(); i++) {
			if(palabrasClave.get(i).equals(palabra)) {
				return true;
			}
		}
		return false;
	}
	@Override
	public int getCantidadNoticias() {
		return 1;
	}


	@Override
	public ArrayList<Noticia> buscar(Condicion c) {
		ArrayList<Noticia> resultado = new ArrayList<>();
		if(c.cumple(this)) {
			resultado.add(this);
		}
		return resultado;
	}
	
	@Override
	public ArrayList<String> getLinks() {
		ArrayList<String> resultado = new ArrayList<>();
		resultado.add(link);
		return resultado;
	}
	
	@Override
	public ElementoNoticia getCopia(Condicion c) {
		if(c.cumple(this)) {
			return new Noticia(this.getTitulo(), this.getIntroduccion(), this.getTexto(), this.getAutor(), this.getLink());
		}
		return null; 
	}

	public String getIntroduccion() {
		return introduccion;
	}

	public void setIntroduccion(String introduccion) {
		this.introduccion = introduccion;
	}

	public String getTexto() {
		return texto;
	}

	public void setTexto(String texto) {
		this.texto = texto;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public String getLink() {
		return link;
	}	
	
	public void setLink(String link) {
		this.link = link;
	}

	

	




	

	
}
