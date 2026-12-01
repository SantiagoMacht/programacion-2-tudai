package Series;

public class Episodio {
	String titulo;
	String desc;
	boolean visto;
	int calificacion;
	
	public Episodio (String titulo, String desc) {
		this.titulo = titulo;
		this.desc = desc;
		this.visto = false;
		this.calificacion = -1;
	}
	
	public void setCalificacion(int c) {
		if(c >= 1 && c <= 5) {
			this.calificacion = c;
		} else {System.out.println("calificacion invalida");} // no sé cómo hacer para poner el mensaje en el main
	}
	
	public int getcalificacion() {
		return calificacion;
	}
	
	public void setVisto (boolean v) {// no tengo en claro cómo usar el this. 
		visto = v;
	}
	
	public boolean getVisto () {
		return visto;
	}
}
