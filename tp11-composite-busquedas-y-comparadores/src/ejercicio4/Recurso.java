package ejercicio4;

import java.time.LocalDate;

public abstract class Recurso {
	private String nombre;
	private LocalDate FechaIni;
	private LocalDate FechaFin;		//getters y setters
	
	public Recurso(String nombre, LocalDate fechaIni, LocalDate fechaFin) {
		this.nombre = nombre;
		this.FechaIni = fechaIni;
		this.FechaFin = fechaFin;	
	}
	
	public abstract boolean sePuedeAsignar(TareaTerminal t);

	@Override
	public boolean equals(Object obj) {
		Recurso that = (Recurso) obj;
		return this.getNombre().equals(that.getNombre());
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public LocalDate getFechaIni() {
		return FechaIni;
	}

	public void setFechaIni(LocalDate fechaIni) {
		FechaIni = fechaIni;
	}

	public LocalDate getFechaFin() {
		return FechaFin;
	}

	public void setFechaFin(LocalDate fechaFin) {
		FechaFin = fechaFin;
	}
	
	
	
	
}
