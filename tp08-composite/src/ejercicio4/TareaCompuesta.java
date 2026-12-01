package ejercicio4;

import java.util.ArrayList;

public class TareaCompuesta extends Tarea {

	private String especialidad;
	private ArrayList<Tarea> tareas;
	private int minutosAgregadosTarea;
	
	public TareaCompuesta(String nombre, String especialidad) {
		this.especialidad = especialidad;
		this.tareas = new ArrayList<>();
	}
	
	@Override
	public double getCosto() {
		double costo = 0;
		for(int i = 0; i < tareas.size(); i++) {
			costo += tareas.get(i).getCosto();
		}
		return costo;
	}

	@Override
	public int getTiempoEstimado() {
		int tiempoTareas = 0;
		for(int i = 0; i < tareas.size(); i++) {
			tiempoTareas += tareas.get(i).getTiempoEstimado();
			if(minutosAgregadosTarea > 0) {
				tiempoTareas += minutosAgregadosTarea;
			}
		}
		return tiempoTareas;
	}
	
	@Override
	public String getAccion(){
		String resultado = "<";
		for(int i = 0; i < tareas.size(); i++) {
			resultado +='"';
			resultado += tareas.get(i).getAccion();
			resultado +='"';
		}
		resultado += ">";
		return resultado;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}
	
	public ArrayList<Tarea> getTareas(){
		return new ArrayList<>(tareas);
	}

	public int getMinutosAgregadosTarea() {
		return minutosAgregadosTarea;
	}

	public void setMinutosAgregadosTarea(int minutosAgregadosTarea) {
		this.minutosAgregadosTarea = minutosAgregadosTarea;
	}

}
