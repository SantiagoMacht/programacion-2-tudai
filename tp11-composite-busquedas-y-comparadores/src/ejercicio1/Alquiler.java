package ejercicio1;
import java.time.LocalDate;

public class Alquiler {
	private LocalDate fecha;
	private int idCancha;
	private double monto;
	
	public Alquiler(LocalDate fecha, int idCancha, double monto) {
		this.fecha = fecha;
		this.idCancha = idCancha;
		this.monto = monto;
	}
	

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public int getIdCancha() {
		return idCancha;
	}

	public void setIdCancha(int idCancha) {
		this.idCancha = idCancha;
	}

	public double getMonto() {
		return monto;
	}

	public void setMonto(double monto) {
		this.monto = monto;
	}
	
}
