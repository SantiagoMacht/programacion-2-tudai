package ejercicio4;
import java.time.LocalDate;


public class Contingente {
	private String nombre;
	private int pasaporte;
	private LocalDate fechaNacimiento;
	Estado estado;
	
	public Contingente (String nombre, int pasaporte, LocalDate fechaNacimiento, Estado estado) {
		this.nombre = nombre;
		this.pasaporte = pasaporte;
		this.fechaNacimiento = fechaNacimiento;
		this.estado = estado;
	}
	
	public boolean puedeParticiparEvento() {
		boolean enConcentracion = this.estado.isEnConcentracion();
		boolean enPaisOrigen = this.estado.isEnPaisOrigen();
		if(enConcentracion && enPaisOrigen) {
			return true;
		}
		return false;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getPasaporte() {
		return pasaporte;
	}

	public void setPasaporte(int pasaporte) {
		this.pasaporte = pasaporte;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

}
