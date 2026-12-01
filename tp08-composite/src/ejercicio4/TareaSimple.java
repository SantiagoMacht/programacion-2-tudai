package ejercicio4;

public class TareaSimple extends Tarea {
	private String accion;
	private double costo;
	private int tiempoEstimado;
	
	public TareaSimple(String accion, double costo, int tiempoEstimado) {
		this.accion = accion;
		this.costo = costo;
		this.tiempoEstimado = tiempoEstimado;
	}
	
	@Override
	public double getCosto() {
		// TODO Auto-generated method stub
		return costo;
	}

	@Override
	public int getTiempoEstimado() {
		// TODO Auto-generated method stub
		return tiempoEstimado;
	}

	public String getAccion() {
		return accion;
	}

	public void setAccion(String accion) {
		this.accion = accion;
	}
	
	public String toString() {
		return accion;
	}

}
