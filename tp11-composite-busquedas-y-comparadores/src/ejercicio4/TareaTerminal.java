package ejercicio4;

import java.time.LocalDate;
import java.util.ArrayList;

import ejercicio4.Condiciones.Condicion;

public class TareaTerminal extends ElementoTarea {
	private ArrayList<Recurso> recursos;
	private LocalDate fechaInicioEstimada;
	private LocalDate fechaFinEstimada;
	private LocalDate fechaInicioReal;
	private LocalDate fechaFinReal;
	private String estadoTarea;
	
	public TareaTerminal(String nombre, LocalDate fechaIni, LocalDate fechaFin) {
		super(nombre);
		this.recursos = new ArrayList<>();
		this.fechaInicioEstimada = fechaIni;
		this.fechaFinEstimada = fechaFin;
	}
	
	public void addRecurso(Recurso r) {
		if(r.sePuedeAsignar(this)) {
			recursos.add(r);
		}
	}
	
	public boolean contieneRecurso(Recurso r) {
		return recursos.contains(r);
	}
	
	@Override
	public LocalDate getFechaIni() {
		if(fechaInicioReal == null) {
			return fechaInicioEstimada;
		}
		return fechaInicioReal;
	}
	
	@Override
	public LocalDate getFechaFin() {
		if(fechaFinReal == null) {
			return fechaFinEstimada;
		}
		return fechaFinReal;
	}
	
	@Override
	public ArrayList<Recurso> getRecursos(){
		return new ArrayList<>(recursos);
	}
	
	@Override
	public ArrayList<TareaTerminal> buscarTareas(Condicion cc) {
		ArrayList<TareaTerminal> resultado = new ArrayList<>();
		if(cc.cumple(this)) {
			resultado.add(this);
		}
		return resultado;
	}
	
	@Override
	public int getDuracionEstimada() {
		return (int) getFechaInicioEstimada().until(getFechaFinEstimada()).getDays();
	}
	

	public LocalDate getFechaInicioEstimada() {
		return fechaInicioEstimada;
	}

	public void setFechaInicioEstimada(LocalDate fechaInicioEstimada) {
		this.fechaInicioEstimada = fechaInicioEstimada;
	}

	public LocalDate getFechaFinEstimada() {
		return fechaFinEstimada;
	}

	public void setFechaFinEstimada(LocalDate fechaFinEstimada) {
		this.fechaFinEstimada = fechaFinEstimada;
	}

	public LocalDate getFechaInicioReal() {
		return fechaInicioReal;
	}

	public void setFechaInicioReal(LocalDate fechaInicioReal) {
		this.fechaInicioReal = fechaInicioReal;
	}

	public LocalDate getFechaFinReal() {
		return fechaFinReal;
	}

	public void setFechaFinReal(LocalDate fechaFinReal) {
		this.fechaFinReal = fechaFinReal;
	}

	public String getEstadoTarea() {
		return estadoTarea;
	}

	public void setEstadoTarea(String estadoTarea) {
		this.estadoTarea = estadoTarea;
	}

	

	

	

	
	
	
}
