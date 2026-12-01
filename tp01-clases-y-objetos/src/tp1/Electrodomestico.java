package tp1;

public class Electrodomestico {
	
	String nombre;
	int precioBase;
	String color;
	int kw;
	int peso;
	
	
	public Electrodomestico(String nombre) {
		this.nombre = nombre;
		this.precioBase = 100;
		this.color = "gris plata";
		this.kw = 10;
		this.peso = 2;
	}
	
	public boolean esBajoConsumo() {
		return (this.kw < 45);
	}
	
	public double balance() {
		return (this.precioBase/this.peso);
	}
	
	public boolean esAltaGama() {
		double gama = balance();
		return (gama > 3);
	}
}

