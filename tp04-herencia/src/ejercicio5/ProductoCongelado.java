package ejercicio5;

import java.time.LocalDate;

public class ProductoCongelado extends ProductoRefrigerado {
	
	public ProductoCongelado (LocalDate fechaVencimiento, int numeroLote, LocalDate fechaEnvasado, String granjaOrigen, int codeOrg, int tempRecom) {
		super(fechaVencimiento, numeroLote, fechaEnvasado, granjaOrigen, codeOrg, tempRecom);
	}
	
	public String toString() {
		return "----producto Congelado-----"
				+ "fecha de vencimiento = "+ this.getFechaVencimiento() +
				  "numero de lote = " + this.getNumeroLote()+
				  "fecha de envasado = " + this.getFechaEnvasado()+
				  "granja de origen = " + this.getGranjaOrigen()+
				  "codigo del organismo de supervisión alimentaria = " + this.getCodeOrg()+
				  "temperatura de mantenimiento recomendada = " + this.getTempRecom();
	}

}
