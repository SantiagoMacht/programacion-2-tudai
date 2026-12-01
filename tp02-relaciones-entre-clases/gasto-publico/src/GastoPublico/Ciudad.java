package GastoPublico;

public class Ciudad {
	String nombre;
	int habitantes;
	Impuesto impuestos;
	double gasto;
	
	public Ciudad(Impuesto impuestos, double gasto, String nombre) {
		this.habitantes = 100000;
		this.impuestos = impuestos;
		this.gasto = gasto;
		this.nombre = nombre;
	}
	
	public Ciudad(int habitantes, Impuesto impuestos, double gasto, String nombre) {
		this.habitantes = habitantes;
		this.impuestos = impuestos;
		this.gasto = gasto;
		this.nombre = nombre;
	}
	
	public double getMontoRecaudado() {
		double montoRecaudado = 0;
		montoRecaudado = impuestos.getMontoImpuestos();
		return montoRecaudado;
	}
	
	public double getGasto() {
		return gasto;
	}
	
	public boolean tieneDeficit() {
		double recaudacion = getMontoRecaudado();
		return (gasto > recaudacion);
	}
	
	public String getNombreCiudad() {
		return nombre;
	}
}



