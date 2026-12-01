package ejercicio5;
import java.time.LocalDate;

public class ProductoCongeladoAgua extends ProductoCongelado {
	private double gsxlda;
	
	public ProductoCongeladoAgua (LocalDate fechaVencimiento, int numeroLote, LocalDate fechaEnvasado, String granjaOrigen, int codeOrg, int tempRecom, double gsxlda) {
		super (fechaVencimiento, numeroLote, fechaEnvasado, granjaOrigen, codeOrg, tempRecom);
		this.gsxlda = gsxlda;
	}

	public double getGsxlda() {
		return gsxlda;
	}

	public void setGsxlda(double gsxlda) {
		this.gsxlda = gsxlda;
	}
	
	public String toString() {
		return "----producto Congelado por agua-----"
				+ "fecha de vencimiento = "+ this.getFechaVencimiento() +
				  "numero de lote = " + this.getNumeroLote()+
				  "fecha de envasado = " + this.getFechaEnvasado()+
				  "granja de origen = " + this.getGranjaOrigen()+
				  "codigo del organismo de supervisión alimentaria = " + this.getCodeOrg()+
				  "temperatura de mantenimiento recomendada = " + this.getTempRecom()+
				  "la salinidad del agua al momento de congelar / litro de agua = " + this.getGsxlda();
	}	
}
