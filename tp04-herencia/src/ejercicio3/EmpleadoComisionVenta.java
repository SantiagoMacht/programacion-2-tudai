package ejercicio3;

public class EmpleadoComisionVenta extends Empleado{
	protected double comision;
	
	public EmpleadoComisionVenta (String nombre, double sueldo, double comision) {
		super(nombre, sueldo);
		this.comision = comision;
	}
	
	public double getSueldo () {
		double sueldoFinal = super.getSueldo();
		sueldoFinal += comision;
		return sueldoFinal;
	}

}
