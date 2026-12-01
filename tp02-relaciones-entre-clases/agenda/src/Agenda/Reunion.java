package Agenda;

public class Reunion {
	String lugar;
	Participante[] participantes;
	String tema;
	int duracionMinutos;
	
	public Reunion (String lugar, Participante[] participantes, String tema, int duracionMinutos) {
		this.lugar = lugar;
		this.participantes = new Participante [participantes.length];
		this.tema = tema;
		this.duracionMinutos = duracionMinutos;
	}
	
	public void setLugar (String lugar) {
		this.lugar = lugar;
	}
	
	public String getLugar() {
		return this.lugar;
	}
	
	public void setParticipantes (Participante[] participantes) {
		this.participantes = participantes;
	}
	
	public String getParticipantes() {
		String aux = "";
		for(int i = 0; i < participantes.length; i++) {
			 aux += participantes[i].getNombre();
			 aux +=", ";
		}
		return aux;
	}
	
	public void setTema(String tema) {
		this.tema = tema;
	}
	
	public String getTema() {
		return this.tema;
	}
	
	public void setDuracion(int duracion) {
		this.duracionMinutos = duracion;
	}
	
	public int getDuracion() {
		return this.duracionMinutos;
	}
	
	
}
