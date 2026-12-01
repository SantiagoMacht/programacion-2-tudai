package ejercicio2;

public abstract class Envio {
	private static int id;
	private int numTracking;
	
	public Envio() {
		id++;
		this.numTracking = id;
	}
	
	public abstract double getPeso();
	public abstract String getDestino();
}
