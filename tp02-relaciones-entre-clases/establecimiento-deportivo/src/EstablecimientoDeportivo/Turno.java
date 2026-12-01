package EstablecimientoDeportivo;
import java.time.LocalDate;

public class Turno {
	Cancha canchas;
	LocalDate fecha;
	
	public Turno (Cancha cancha, LocalDate fecha) {
        this.canchas = cancha;
        this.fecha = fecha;
    }

	public Cancha getCancha() {
		return canchas;
	}

	public void setCancha(Cancha canchas) {
		this.canchas = canchas;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
}
