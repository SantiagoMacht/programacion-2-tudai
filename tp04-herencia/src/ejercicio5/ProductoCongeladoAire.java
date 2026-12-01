package ejercicio5;

import java.time.LocalDate;

public class ProductoCongeladoAire extends ProductoCongelado {
	private ComposicionAire composicion;
	
	public ProductoCongeladoAire (LocalDate fechaVencimiento, int numeroLote, LocalDate fechaEnvasado, String granjaOrigen, int codeOrg, int tempRecom, ComposicionAire composicion) {
		super (fechaVencimiento, numeroLote, fechaEnvasado, granjaOrigen, codeOrg, tempRecom);
		this.composicion = composicion;
	}

	public ComposicionAire getComposicion() {
		return composicion;
	}

	public void setComposicion(ComposicionAire composicion) {
		this.composicion = composicion;
	}
	
	public String toString() {
		return "----producto Congelado por aire-----"
				+ "fecha de vencimiento = "+ this.getFechaVencimiento() +
				  "numero de lote = " + this.getNumeroLote()+
				  "fecha de envasado = " + this.getFechaEnvasado()+
				  "granja de origen = " + this.getGranjaOrigen()+
				  "codigo del organismo de supervisión alimentaria = " + this.getCodeOrg()+
				  "temperatura de mantenimiento recomendada = " + this.getTempRecom()+
				  "% de nitrogeno = " + this.composicion.getNitrogeno()+
				  "% de oxigeno = " + this.composicion.getOxigeno()+
				  "% de dioxido de carbono = " + this.composicion.getDioxidoCarbono()+
				  "% de vapor de agua = " + this.composicion.getVaporAgua();
	}

}
