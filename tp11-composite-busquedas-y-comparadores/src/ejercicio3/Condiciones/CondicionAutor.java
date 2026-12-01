package ejercicio3.Condiciones;

import ejercicio3.Noticia;

public class CondicionAutor extends Condicion {
	private String autor;
	
	public CondicionAutor(String autor) {
		this.autor = autor;
	}
	@Override
	public boolean cumple(Noticia n) {
		return n.getAutor().equals(autor);
	}

}
