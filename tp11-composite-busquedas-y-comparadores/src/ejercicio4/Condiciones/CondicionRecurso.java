package ejercicio4.Condiciones;

import ejercicio4.Recurso;
import ejercicio4.TareaTerminal;

public class CondicionRecurso extends Condicion{
	private Recurso rr;
	
	public CondicionRecurso(Recurso rr) {
		this.rr = rr;
	}

	@Override
	public boolean cumple(TareaTerminal tt) {
		return tt.contieneRecurso(rr);
	}
	
	
}
