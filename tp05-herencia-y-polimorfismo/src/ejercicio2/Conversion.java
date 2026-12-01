package ejercicio2;

public class Conversion {
	final static double CENTIMETROPULGADA = 2.54;
	final static double LIBRAKILOGRAMO = 0.453592;
	final static double GALONLITRO = 3.78541;
	
	public static double centimetrosAPulgadas(double centimetro) {
		return centimetro/CENTIMETROPULGADA;
	}
	
	public static double pulgadasACentrimetros(double pulgada) {
		return pulgada * CENTIMETROPULGADA;
	}
	
	public static double libraAKilogramo(double libra) {
		return libra/LIBRAKILOGRAMO;
	}
	
	public static double kilogramoALibra(double kilo) {
		return kilo * LIBRAKILOGRAMO;
	}
	
	public static double galonALitros(double galon) {
		return galon/GALONLITRO;
	}
	
	public static double litroAGalon(double litro) {
		return litro * GALONLITRO;
	}
	
	public static void main(String[] args) {
		double centimetros = 10.0;
        double pulgadas = Conversion.centimetrosAPulgadas(centimetros);
        System.out.println(centimetros + " centímetros son " + pulgadas + " pulgadas.");
	}
	
	
	
}
