package ejercicio5;

public class ComposicionAire {
	private double nitrogeno;
	private double oxigeno;
	private double dioxidoCarbono;
	private double vaporAgua;
	
	public ComposicionAire (double nitrogeno, double oxigeno, double dioxidoCarbono, double vaporAgua) {
		this.nitrogeno = nitrogeno;
		this.oxigeno = oxigeno;
		this.dioxidoCarbono = dioxidoCarbono;
		this.vaporAgua = vaporAgua;
	}

	public double getNitrogeno() {
		return nitrogeno;
	}

	public void setNitrogeno(double nitrogeno) {
		this.nitrogeno = nitrogeno;
	}

	public double getOxigeno() {
		return oxigeno;
	}

	public void setOxigeno(double oxigeno) {
		this.oxigeno = oxigeno;
	}

	public double getDioxidoCarbono() {
		return dioxidoCarbono;
	}

	public void setDioxidoCarbono(double dioxidoCarbono) {
		this.dioxidoCarbono = dioxidoCarbono;
	}

	public double getVaporAgua() {
		return vaporAgua;
	}

	public void setVaporAgua(double vaporAgua) {
		this.vaporAgua = vaporAgua;
	}
	
	
}
