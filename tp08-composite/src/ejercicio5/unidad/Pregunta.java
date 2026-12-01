package ejercicio5;

import java.util.ArrayList;

public class Pregunta extends ElementoExamen {
	private String enunciado;
	private int puntaje;
	private int tiempoEstimado;
	private ArrayList<String> conceptos;
	
	public Pregunta (String enunciado, int puntaje, int tiempoEstimado) {
		this.enunciado = enunciado;
		this.puntaje = puntaje;
		this.tiempoEstimado = tiempoEstimado;
	}
	@Override
	public int getPuntaje() {
		return puntaje;
	}

	@Override
	public int getTiempoEstimado() {
		return tiempoEstimado;
	}

	@Override
	public ArrayList<String> getConceptos() {
		return new ArrayList<String>(conceptos);
	}
	
	public void addConcepto(String c) {
		if(!conceptos.contains(c)) {
			conceptos.add(c);
		}
	}
	
	public String getEnunciado() {
		return enunciado;
	}

}
