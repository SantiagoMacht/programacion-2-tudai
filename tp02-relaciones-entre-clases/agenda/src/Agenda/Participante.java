package Agenda;

public class Participante {
	String nombre;
	int telefono;
	String mail;
	
	public Participante (String nombre, int telefono, String mail) {
		this.nombre = nombre;
		this.telefono = telefono;
		this.mail = mail;
	}
	
	public String getNombre() {
		return this.nombre;
	}
}

