package ejercicio4;

public class Alumno {
	private String nombre;
	private boolean asignado;
	private boolean tieneFam;
	private Cualidad cualidades;
	private String casa;
	
	public Alumno(String nombre, boolean tieneFam, Cualidad cualidades) {
		this.nombre = nombre;
		this.asignado = false;
		this.tieneFam = tieneFam;
		this.cualidades = cualidades;
		this.casa = "sin asignar";
	}
	
	public String toString() {
		return " nombre: "+ getNombre()+ "\n" +
			   " fue asignado?: "+isAsignado()+ "\n" +
			   " tiene familia cursando?: "+isTieneFam()+ "\n" +
			   " casa: "+getCasa();
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public boolean isAsignado() {
		return asignado;
	}

	public void setAsignado(boolean asignado) {
		this.asignado = asignado;
	}

	public boolean isTieneFam() {
		return tieneFam;
	}

	public void setTieneFam(boolean tieneFam) {
		this.tieneFam = tieneFam;
	}

	public Cualidad getCualidades() {
		return cualidades;
	}

	public void setCualidades(Cualidad cualidades) {
		this.cualidades = cualidades;
	}

	public String getCasa() {
		return casa;
	}

	public void setCasa(String casa) {
		this.casa = casa;
	}
}
