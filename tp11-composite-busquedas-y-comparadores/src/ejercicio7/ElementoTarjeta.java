package ejercicio7;

import java.util.ArrayList;

import ejercicio7.Condiciones.Condicion;

public abstract class ElementoTarjeta {
	public abstract double getGastoBateria();
	public abstract int getTiempoEjecucion();
	public abstract int getCantTarjetas();
	public abstract ElementoTarjeta getCopiaRestringida(Condicion cc);
	public abstract ArrayList<String> getInstrucciones();
	
}
