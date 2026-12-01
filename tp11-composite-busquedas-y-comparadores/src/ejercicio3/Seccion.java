package ejercicio3;

import java.util.ArrayList;

import ejercicio3.Condiciones.Condicion;

public class Seccion extends ElementoNoticia {
	private String desc;
	private String img;
	private ArrayList<ElementoNoticia> elementos;
	
	public Seccion (String titulo, String desc, String img) {
		super(titulo);
		this.desc = desc;
		this.img = img;
		this.elementos = new ArrayList<>();
	}
	
	@Override
	public int getCantidadNoticias() {
		int resultado = 0;
		for(int i = 0; i < elementos.size(); i++) {
			resultado += elementos.get(i).getCantidadNoticias();
		}
		return resultado;
	}

	@Override
	public ArrayList<Noticia> buscar(Condicion c) {
		ArrayList<Noticia> resultado = new ArrayList<>();
		for(int i = 0; i < elementos.size(); i++) {
			resultado.addAll(elementos.get(i).buscar(c));
		}
		return resultado;
	}
	
	@Override
	public ArrayList<String> getLinks() {
		ArrayList<String> resultado = new ArrayList<>();
		for(int i = 0; i < elementos.size(); i++) {
			resultado.addAll(elementos.get(i).getLinks());
		}
		return resultado;
	}
	
	@Override
	public ElementoNoticia getCopia(Condicion c) {
		Seccion copia = new Seccion(this.getTitulo(), this.getDesc(), this.getImg());
		for(int i = 0; i < elementos.size(); i++) {
			ElementoNoticia copiaHijo = elementos.get(i).getCopia(c);
			if(copiaHijo != null) {
				copia.add(elementos.get(i).getCopia(c));
			}
		}
		if(copia.tieneElementos()) {
			return copia;
		}
		return null;
	}
	
	public boolean tieneElementos() {
		return !elementos.isEmpty();
	}
	
	@Override
	public ArrayList<String> mapear() {
		// TODO Auto-generated method stub
		return null;
	}

	
	public void add(ElementoNoticia e) {
		elementos.add(e);
	}

	public String getDesc() {
		return desc;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}

	public String getImg() {
		return img;
	}

	public void setImg(String img) {
		this.img = img;
	}

	
	

	

	
}
