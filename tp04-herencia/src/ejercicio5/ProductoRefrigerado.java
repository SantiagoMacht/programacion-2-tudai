package ejercicio5;

import java.time.LocalDate;

public class ProductoRefrigerado extends ProductoFresco {
	private int codeOrg;
	private int tempRecom;
	
	public ProductoRefrigerado (LocalDate fechaVencimiento, int numeroLote, LocalDate fechaEnvasado, String granjaOrigen, int codeOrg, int tempRecom) {
		super(fechaVencimiento, numeroLote, fechaEnvasado, granjaOrigen);
		this.codeOrg = codeOrg;
		this.tempRecom = tempRecom;
	}

	public int getCodeOrg() {
		return codeOrg;
	}

	public void setCodeOrg(int codeOrg) {
		this.codeOrg = codeOrg;
	}

	public int getTempRecom() {
		return tempRecom;
	}

	public void setTempRecom(int tempRecom) {
		this.tempRecom = tempRecom;
	}
	
	public String toString() {
		return "----producto Refrigerado-----"
				+ "fecha de vencimiento = "+ this.getFechaVencimiento() +
				  "numero de lote = " + this.getNumeroLote()+
				  "fecha de envasado = " + this.getFechaEnvasado()+
				  "granja de origen = " + this.getGranjaOrigen()+
				  "codigo del organismo de supervisión alimentaria = " + this.getCodeOrg()+
				  "temperatura de mantenimiento recomendada = " + this.getTempRecom();
	}
	
}
