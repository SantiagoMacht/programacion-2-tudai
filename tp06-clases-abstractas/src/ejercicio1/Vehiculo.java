package ejercicio1;

public class Vehiculo extends Item{
	private String marca;
	private int km;
	private String patente;
	private String tipo;
	private boolean disponible;
	
	public Vehiculo (String titulo, String marca, int km, String patente, String tipo, boolean disponible) {
		super(titulo);
		this.marca = marca;
		this.km = km;
		this.patente = patente;
		this.tipo = tipo;
		this.disponible = disponible;
	}
	
	@Override
	public boolean puedeAlquilar() {
		return isDisponible();
	}

	@Override
	public void alquilar() {
		setDisponible(false);
	}

	@Override
	public void devolver() {
		setDisponible(true);
		
	}
	public void mostrarInfo() {
        System.out.println("Vehículo: " + this.getTitulo() + ", Marca: " + this.getMarca() + ", Kms: " + this.getKm() + ", Patente: " + this.getPatente());
    }

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public int getKm() {
		return km;
	}

	public void setKm(int km) {
		this.km = km;
	}

	public String getPatente() {
		return patente;
	}

	public void setPatente(String patente) {
		this.patente = patente;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
	public boolean isDisponible() {
		return disponible;
	}

	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}

	
}
