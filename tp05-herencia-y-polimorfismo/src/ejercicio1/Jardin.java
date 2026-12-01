package ejercicio1;

import java.time.LocalDate;

public class Jardin {
	private String nombreCientifico;
	private String nombreComun;
	private String paisOrigen;
	private LocalDate fechaCompra;
	private int id;
	private static int contadorId;
	
	public Jardin (String nombreCientifico, String nombreComun, String paisOrigen, LocalDate fechaCompra) {
		this.nombreCientifico = nombreCientifico;
		this.nombreComun = nombreComun;
		this.paisOrigen = paisOrigen;
		this.fechaCompra = fechaCompra;
		Jardin.incrementarContador();
		this.id = contadorId;
		
	}
	
	public static void incrementarContador() {
		contadorId++;
	}
	
	public static int getContadorId() {
		return contadorId;
	}
	
	

	public String getNombreCientifico() {
		return nombreCientifico;
	}

	public void setNombreCientifico(String nombreCientifico) {
		this.nombreCientifico = nombreCientifico;
	}

	public String getNombreComun() {
		return nombreComun;
	}

	public void setNombreComun(String nombreComun) {
		this.nombreComun = nombreComun;
	}

	public String getPaisOrigen() {
		return paisOrigen;
	}

	public void setPaisOrigen(String paisOrigen) {
		this.paisOrigen = paisOrigen;
	}

	public LocalDate getFechaCompra() {
		return fechaCompra;
	}

	public void setFechaCompra(LocalDate fechaCompra) {
		this.fechaCompra = fechaCompra;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	public String toString () {
		return " id: "+ getId()+
				" nombre Cientifico: "+ getNombreCientifico()+
				" nombre Comun: "+ getNombreComun()+
				" Pais de origen: "+ getPaisOrigen()+
				" fecha de compra: "+ getFechaCompra();
	}

	

	
	
}
