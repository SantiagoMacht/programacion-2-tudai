package ejercicio5;

import java.time.LocalDate;

public class ProductoCongeladoNitrogeno extends ProductoCongelado {
	private String metodoCongelacion;
	private int tiempoExposicionNitrogeno;
	
	public ProductoCongeladoNitrogeno (LocalDate fechaVencimiento, int numeroLote, LocalDate fechaEnvasado, String granjaOrigen, int codeOrg, int tempRecom, String metodoCongelacion, int tiempoExposicionNitrogeno) {
		super (fechaVencimiento, numeroLote, fechaEnvasado, granjaOrigen, codeOrg, tempRecom);
		this.metodoCongelacion = metodoCongelacion;
		this.tiempoExposicionNitrogeno = tiempoExposicionNitrogeno;
	}

	public String getMetodoCongelacion() {
		return metodoCongelacion;
	}

	public void setMetodoCongelacion(String metodoCongelacion) {
		this.metodoCongelacion = metodoCongelacion;
	}

	public int getTiempoExposicionNitrogeno() {
		return tiempoExposicionNitrogeno;
	}

	public void setTiempoExposicionNitrogeno(int tiempoExposicionNitrogeno) {
		this.tiempoExposicionNitrogeno = tiempoExposicionNitrogeno;
	}
	
	public String toString() {
		return "----producto Congelado por nitrogeno-----"
				+ "fecha de vencimiento = "+ this.getFechaVencimiento() +
				  "numero de lote = " + this.getNumeroLote()+
				  "fecha de envasado = " + this.getFechaEnvasado()+
				  "granja de origen = " + this.getGranjaOrigen()+
				  "codigo del organismo de supervisión alimentaria = " + this.getCodeOrg()+
				  "temperatura de mantenimiento recomendada = " + this.getTempRecom()+
				  "metodo de congelacion = " + this.getMetodoCongelacion()+
				  "tiempo de exposición al nitrogeno en segundos = " + this.getTiempoExposicionNitrogeno();
	}
}
