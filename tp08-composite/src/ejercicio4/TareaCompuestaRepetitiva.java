package ejercicio4;

public class TareaCompuestaRepetitiva extends TareaCompuesta {
	private int repeticiones;
	public TareaCompuestaRepetitiva(String nombre, String especialidad, int repeticiones) {
		super(nombre, especialidad);
		this.repeticiones = repeticiones;
	}
	
	@Override
	public String getAccion() {
		String resultado = "";
		for(int i = 0; i < repeticiones; i++) {
			super.getAccion();
		}
		return resultado;
	}

	@Override
	public double getCosto() {
		return (super.getCosto()) * (getRepeticiones()) ;
	}

	@Override
	public int getTiempoEstimado() {
		return (super.getTiempoEstimado()) * (getRepeticiones());
	}

	public int getRepeticiones() {
		return repeticiones;
	}

	public void setRepeticiones(int repeticiones) {
		this.repeticiones = repeticiones;
	}
	
}
