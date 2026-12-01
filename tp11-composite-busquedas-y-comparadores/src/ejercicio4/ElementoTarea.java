package ejercicio4;

import java.time.LocalDate;
import java.util.ArrayList;

import ejercicio4.Condiciones.Condicion;

public abstract class ElementoTarea {
	private String nombre;
	
	public ElementoTarea(String nombre) {
		this.nombre = nombre;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public abstract LocalDate getFechaIni();
	public abstract LocalDate getFechaFin();
	public abstract ArrayList<Recurso> getRecursos();
	public abstract ArrayList<TareaTerminal> buscarTareas(Condicion cc);
	public abstract int getDuracionEstimada();
	
	
}
