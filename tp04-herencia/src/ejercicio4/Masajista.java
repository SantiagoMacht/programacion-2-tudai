package ejercicio4;

import java.time.LocalDate;

public class Masajista extends Contingente {
	private String titulos;
	private int aniosxp;
	
	public Masajista (String nombre, int pasaporte, LocalDate fechaNacimiento, Estado estado, String titulos, int aniosxp) {
		super(nombre, pasaporte, fechaNacimiento, estado);
		this.titulos = titulos;
		this.aniosxp = aniosxp;
	}

	public String getTitulos() {
		return titulos;
	}

	public void setTitulos(String titulos) {
		this.titulos = titulos;
	}

	public int getAniosxp() {
		return aniosxp;
	}

	public void setAniosxp(int aniosxp) {
		this.aniosxp = aniosxp;
	}
}
