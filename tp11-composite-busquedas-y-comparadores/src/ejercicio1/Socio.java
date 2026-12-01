package ejercicio1;

import java.util.ArrayList;

import ejercicio1.Condiciones.Condicion;

public class Socio {
	private String nombre;
	private String apellido;
	private int edad;
	private boolean cuotaPaga;
	private ArrayList<Alquiler> alquileres;
	
	public Socio(String nombre, String apellido, int edad) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
		this.cuotaPaga = true;
	}
	
	public boolean cumple (Condicion c) {
		return c.cumple(this);
	}
	
	public int getCantidadAlquileresCancha(int cancha) {
		int cant = 0;
		for(int i = 0; i < alquileres.size(); i++) {
			if(alquileres.get(i).getIdCancha() == cancha) {
				cant++;
			}
		}
		return cant;
	}
	
	public boolean alquiloCancha(int cancha) {
		for(int i = 0; i < alquileres.size(); i++) {
			Alquiler a = alquileres.get(i);
			if(a.getIdCancha() == cancha) {
				return true;
			}
		}
		return false;
	}
	
	public boolean alquiloMontoMenor(int monto) {
		for(int i = 0; i < alquileres.size(); i++) {
			Alquiler a = alquileres.get(i);
			if(a.getMonto() > monto) {
				return true;
			}
		}
		return false;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public boolean isCuotaPaga() {
		return cuotaPaga;
	}

	public void setCuotaPaga(boolean cuotaPaga) {
		this.cuotaPaga = cuotaPaga;
	}
	
	
}
