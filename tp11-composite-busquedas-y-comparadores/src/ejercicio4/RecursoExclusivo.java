package ejercicio4;
import java.time.LocalDate;

public class RecursoExclusivo extends Recurso {
	public RecursoExclusivo(String nombre, LocalDate fechaIni, LocalDate fechaFin) {
		super(nombre, fechaIni, fechaFin);
	}
	@Override
	public boolean sePuedeAsignar(TareaTerminal t) {
		return !t.contieneRecurso(this) &&
				this.getFechaIni().isAfter(t.getFechaInicioEstimada()) && 
				this.getFechaFin().isBefore(t.getFechaFinEstimada());
	}
	
}