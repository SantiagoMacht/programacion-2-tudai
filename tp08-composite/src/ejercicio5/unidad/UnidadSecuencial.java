package ejercicio5;

public class UnidadSecuencial extends Unidad {
	public UnidadSecuencial() {
		super();
	}
	
	@Override
	public int getPuntaje() {
		int puntajeTotal = 0;
		for(int i = 0; i < elementos.size(); i++) {
			puntajeTotal += elementos.get(i).getPuntaje();
		}
		return puntajeTotal;
	}

	@Override
	public int getTiempoEstimado() {
		int tiempoEstimado = 0;
		for(int i = 0; i < elementos.size(); i++) {
			tiempoEstimado = elementos.get(i).getTiempoEstimado();
		}
		return tiempoEstimado;
	}

}
