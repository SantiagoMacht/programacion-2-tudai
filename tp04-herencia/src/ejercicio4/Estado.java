package ejercicio4;

public class Estado {
	private boolean viajando;
	private boolean enConcentracion;
	private boolean enPaisOrigen;
	
	public Estado (boolean viajando, boolean enConcentracion, boolean enPaisOrigen) {
		this.viajando = viajando;
		this.enConcentracion = enConcentracion;
		this.enPaisOrigen = enPaisOrigen;
	}

	public boolean isViajando() {
		return viajando;
	}

	public void setViajando(boolean viajando) {
		this.viajando = viajando;
	}

	public boolean isEnConcentracion() {
		return enConcentracion;
	}

	public void setEnConcentracion(boolean enConcentracion) {
		this.enConcentracion = enConcentracion;
	}

	public boolean isEnPaisOrigen() {
		return enPaisOrigen;
	}

	public void setEnPaisOrigen(boolean enPaisOrigen) {
		this.enPaisOrigen = enPaisOrigen;
	}
	
	
}
