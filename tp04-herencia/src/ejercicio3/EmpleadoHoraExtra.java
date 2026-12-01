package ejercicio3;

public class EmpleadoHoraExtra extends Empleado {
	protected int horasExtra;
	protected int montoExtra;
	
	public EmpleadoHoraExtra(String nombre, double sueldo, int horasExtra, int montoExtra) {
		super(nombre, sueldo);
		this.horasExtra = horasExtra;
		this.montoExtra = montoExtra;
	}
	
	public double getSueldo() {
		double monto = 0;
		double sueldoFinal = super.getSueldo();
		
		monto = (montoExtra * horasExtra);
		sueldoFinal += monto;
		return sueldoFinal;
	}

}
