package ejercicio7;

import java.util.ArrayList;

public class BloqueComandoIterativo extends BloqueComando{
	private int iteracion;
	
	public BloqueComandoIterativo(int iteracion) {
		super();
		this.iteracion = iteracion;
	}
	
	@Override
	public int getTiempoEjecucion() {
		return super.getTiempoEjecucion()*getIteracion();
	}

	@Override
	public ArrayList<String> getInstrucciones() {
		ArrayList<String> resultado = new ArrayList<>();
		for(int i = 0; i < iteracion; i++) {
			resultado.addAll(super.getInstrucciones());
		}
		return resultado;
	}

	@Override
	public double getGastoBateria() {
		return super.getGastoBateria() * getIteracion();
	}

	public int getIteracion() {
		return iteracion;
	}

	public void setIteracion(int iteracion) {
		this.iteracion = iteracion;
	}

	
	
	
}
