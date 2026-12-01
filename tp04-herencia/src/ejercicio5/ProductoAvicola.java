package ejercicio5;

import java.time.LocalDate;

public class ProductoAvicola {
	private LocalDate fechaVencimiento;
	private int numeroLote;
	
	public ProductoAvicola(LocalDate fechaVencimiento, int numeroLote) {
		this.fechaVencimiento = fechaVencimiento;
		this.numeroLote = numeroLote;
	}

	public LocalDate getFechaVencimiento() {
		return fechaVencimiento;
	}

	public void setFechaVencimiento(LocalDate fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}

	public int getNumeroLote() {
		return numeroLote;
	}

	public void setNumeroLote(int numeroLote) {
		this.numeroLote = numeroLote;
	}
}
