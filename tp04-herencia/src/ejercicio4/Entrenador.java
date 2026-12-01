package ejercicio4;

import java.time.LocalDate;

public class Entrenador extends Contingente {
	private int identificacion;
	
	public Entrenador (String nombre, int pasaporte, LocalDate fechaNacimiento, Estado estado, int id) {
		super (nombre, pasaporte, fechaNacimiento, estado);
		this.identificacion = id;
	}

	public int getIdentificacion() {
		return identificacion;
	}

	public void setIdentificacion(int identificacion) {
		this.identificacion = identificacion;
	}
}
