package tp1;

public class PuntoGeometrico {
	
	double y;
	double x;
	
	public PuntoGeometrico () {
		this.x = 0;
		this.y = 0;
	}
	
	public PuntoGeometrico (double x, double y) {
		this.x = x;
		this.y = y;
	}
	
	public void desplazar (double dx, double dy) {
		this.x += dx;
		this.y += dy;
	}
	
	public double distanciaEuclidea (PuntoGeometrico B) {
		double ex = this.x - B.x;
		double ey = this.y - B.y;
		return Math.sqrt(ex * ex + ey * ey);
	}
	
	public double getX () {
		return this.x;
	}
	
	public double getY () {
		return this.y;
	}
	
	public void setX (double x) {
		this.x = x;
	}
	
	public void setY (double y) {
		this.y = y;
	}
}
