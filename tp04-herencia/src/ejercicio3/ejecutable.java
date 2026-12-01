package ejercicio3;

public class ejecutable {

	public static void main(String[] args) {
		Empleado empleado = new Empleado("jose", 2000);
		Empleado empleadoHoraExtra = new EmpleadoHoraExtra("juan", 2000, 3, 200);
		Empleado empleadoComisionVenta = new EmpleadoComisionVenta ("carlos", 2000, 800);
		
		System.out.println(empleado.getNombre()+" "+empleado.getSueldo());
		System.out.println(empleadoHoraExtra.getNombre()+" "+empleadoHoraExtra.getSueldo());
		System.out.println(empleadoComisionVenta.getNombre()+" "+empleadoComisionVenta.getSueldo());

	}

}
