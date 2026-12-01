package tp1;

public class Rectangulo {
	PuntoGeometrico p1;
	PuntoGeometrico p2;
	double ancho;
	double altura;
	
	
	public Rectangulo(PuntoGeometrico p1, PuntoGeometrico p2) {
		this.p1 = p1;
		this.p2 = p2;
		this.ancho = calcularAncho();
		this.altura = calcularAltura();
	}
	
	public void desplazarRectangulo (double dx, double dy) {
		p1.desplazar(dx, dy);
		p2.desplazar(dx, dy);
	}
	
	public double calcularAncho(){
		double x1;
		double x2;
		double a;
		double b;
		x1 = p1.getX();
		x2 = p2.getX();
		if(x1 > x2) { // la variable 'a' sería el vertice con mayor x
			a = x1;
			b = x2;
		}else {
			a = x2;
			b = x1;
		}
		return a - b;
	}
	
	public double calcularAltura() {
		double y1;
		double y2;
		double c;
		double d;
		y1 = p1.getY();
		y2 = p2.getY();
		if(y1 > y2) { // la variable 'c' sería el vertice con mayor x
			c = y1;
			d = y2;
		}else {
			c = y2;
			d = y1;
		}
		return c - d;
		
	}
	
	public double calcularArea () {
		return (ancho * altura);
	}
	
	public int comparar(Rectangulo B) {
		double areaA = this.calcularArea();
		double areaB = B.calcularArea();
		
		if(areaA > areaB) {
			return 1;
		} else if (areaA == areaB) {
			return 0;
		} else {return -1;}
	}
	
	
	public boolean esCuadrado() {
		return (ancho == altura);
	}
	
	public double largoSuperior() {
		return ancho;
	}
	
	public String acostadoParado() {
		if (ancho > altura) {
			return "acostado";
		} else {return "parado"; }
	}
}
