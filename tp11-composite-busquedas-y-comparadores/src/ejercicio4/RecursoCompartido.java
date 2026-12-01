package ejercicio4;

import java.time.LocalDate;

public class RecursoCompartido extends Recurso{
	public RecursoCompartido(String nombre, LocalDate fechaIni, LocalDate fechaFin) {
		super(nombre, fechaIni, fechaFin);
	}
	@Override
	public boolean sePuedeAsignar(TareaTerminal t) {
		return true;
	}

}
