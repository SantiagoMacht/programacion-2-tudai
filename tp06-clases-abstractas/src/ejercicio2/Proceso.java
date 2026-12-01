package ejercicio2;

public class Proceso extends Elemento {
	private String nombre;
	private double reqMemoria;
	
	public Proceso (String nombre, double reqMemoria) {
		this.nombre = nombre;
		this.reqMemoria = reqMemoria;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getReqMemoria() {
		return reqMemoria;
	}

	public void setReqMemoria(double reqMemoria) {
		this.reqMemoria = reqMemoria;
	}

	@Override
	public boolean esMayor(Elemento otroElemento) {
		Proceso otroProc = (Proceso) otroElemento;
		return this.getReqMemoria() > otroProc.getReqMemoria();
	}
	
}
