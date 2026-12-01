package EstablecimientoDeportivo;
import java.time.LocalDate;
import java.util.ArrayList;

public class Usuario {
	String nombre;
	ArrayList<Turno> reservaciones;
	
	public Usuario (String nombre) {
		this.nombre = nombre;
		this.reservaciones = new ArrayList<>();
	}
	
	public void agregarReserva(Turno turno) {
		reservaciones.add(turno);
	}
	
	public boolean esSocio() {
		LocalDate dosMesesAtras = LocalDate.now().minusMonths(2);
		int cant = 0;
		for(int i = 0; i < reservaciones.size(); i++) {
			if(reservaciones.get(i).getFecha().isAfter(dosMesesAtras)) {
				cant++;
			}
		}
		return cant >= 4;
	}
	
}
