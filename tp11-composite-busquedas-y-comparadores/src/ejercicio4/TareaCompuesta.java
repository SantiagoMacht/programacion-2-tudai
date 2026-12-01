package ejercicio4;

import java.time.LocalDate;
import java.util.ArrayList;

import ejercicio4.Condiciones.Condicion;

public class TareaCompuesta extends ElementoTarea{
	private ArrayList<ElementoTarea> elementos;
	
	public TareaCompuesta(String nombre) {
		super(nombre);
		this.elementos = new ArrayList<>();
	}
	
	@Override
	public ArrayList<Recurso> getRecursos() {
		ArrayList<Recurso> resultado = new ArrayList<>();
		for(int i = 0; i < elementos.size(); i++) {
			ArrayList<Recurso> ee = elementos.get(i).getRecursos();
			for(int j = 0; i < ee.size(); i++) {
				if(!resultado.contains(ee.get(j))){
					resultado.add(ee.get(j));
				}
			}
		}
		return resultado;
	}

	@Override
	public LocalDate getFechaIni() {
		LocalDate fechaMasTemprana = null;
		LocalDate fecha = null;
		for (int i = 0; i < elementos.size(); i++) {
			fecha = elementos.get(i).getFechaIni();
			if(fecha.isBefore(fechaMasTemprana)) {
				fechaMasTemprana = fecha;
			}
		}
		return fechaMasTemprana;
	}

	@Override
	public LocalDate getFechaFin() {
		LocalDate fechaMasTardia = null;
		LocalDate fecha = null;
		for (int i = 0; i < elementos.size(); i++) {
			fecha = elementos.get(i).getFechaIni();
			if(fecha.isAfter(fechaMasTardia)) {
				fechaMasTardia = fecha;
			}
		}
		return fechaMasTardia;
	}

	@Override
	public ArrayList<TareaTerminal> buscarTareas(Condicion cc) {
		ArrayList<TareaTerminal> resultado = new ArrayList<>();
		for(int i = 0; i < elementos.size(); i++) {
			resultado.addAll(elementos.get(i).buscarTareas(cc));
		}
		return resultado;
	}

	@Override
	public int getDuracionEstimada() {
		int duracion = 0;
		for(int i = 0; i<elementos.size(); i++) {
			duracion += elementos.get(i).getDuracionEstimada();
		}
		return duracion;
	}
	
	
}
