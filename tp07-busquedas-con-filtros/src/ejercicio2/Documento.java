package ejercicio2;

import java.util.ArrayList;

public class Documento {
	private String titulo;
	private ArrayList<String> autores;
	private String contenido;
	private ArrayList<String> palabrasClave;
	
	public Documento (String titulo, String contenido) {
		this.titulo = titulo;
		this.autores = new ArrayList<>();
		this.contenido = contenido;
		this.palabrasClave = new ArrayList<>();
	}

	public String getTitulo() {
		return titulo;
	}
	
	public boolean contienePalabraClave(String palabra) {
		String p;
		for(int i = 0; i < palabrasClave.size(); i++) {
			p = palabrasClave.get(i);
			if(p.equalsIgnoreCase(palabra)) {
				return true;
			}
		}
		return false;
	}
	
	public boolean noTienePalabrasClave() {
		if(palabrasClave.size() > 0) {
			return false;
		} else {return true;}
	}
	
	public boolean contieneAutor(String autor) {
		String a;
		for(int i = 0; i < autores.size(); i++) {
			a = autores.get(i);
			if(autor.equalsIgnoreCase(a)) {
				return true;
			}
		}
		return false;
	}
	
	public boolean contenidoContienePalabra(String palabra) {
		return getContenido().contains(palabra);
		//return contenido.contains(palabra);
	}
	
	public boolean contiene20Palabras() {
		return getContenido().split("\\s+").length > 20;
	}

	public String getContenido() {
		return contenido;
	}
	
	
}
