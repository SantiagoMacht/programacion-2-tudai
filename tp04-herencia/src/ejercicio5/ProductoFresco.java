package ejercicio5;
import java.time.LocalDate;

public class ProductoFresco extends ProductoAvicola {
	private LocalDate fechaEnvasado; 
	private String granjaOrigen;
	
	public ProductoFresco(LocalDate fechaVencimiento, int numeroLote, LocalDate fechaEnvasado, String granjaOrigen) {
		super(fechaVencimiento, numeroLote);
		this.fechaEnvasado = fechaEnvasado;
		this.granjaOrigen = granjaOrigen;
	}

	public LocalDate getFechaEnvasado() {
		return fechaEnvasado;
	}

	public void setFechaEnvasado(LocalDate fechaEnvasado) {
		this.fechaEnvasado = fechaEnvasado;
	}

	public String getGranjaOrigen() {
		return granjaOrigen;
	}

	public void setGranjaOrigen(String granjaOrigen) {
		this.granjaOrigen = granjaOrigen;
	}
	
	public String toString() {
		return "----producto Fresco-----"
				+ "fecha de vencimiento = "+ this.getFechaVencimiento() +
				  "numero de lote = " + this.getNumeroLote()+
				  "fecha de envasado = " + this.getFechaEnvasado()+
				  "granja de origen = " + this.getGranjaOrigen();
	}
	
}
