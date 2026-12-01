package ejercicio5;

public class FiguritaLimitada extends Figurita {
	private int unidadesDisponibles;
	
	public FiguritaLimitada(String nombre, String album, int numero, double precio, int unidadesDisponibles) {
		super(nombre, album, numero, precio);
		this.setUnidadesDisponibles(unidadesDisponibles);
	}

	public int getUnidadesDisponibles() {
		return unidadesDisponibles;
	}

	public void setUnidadesDisponibles(int unidadesDisponibles) {
		this.unidadesDisponibles = unidadesDisponibles;
	}
	
	

}
