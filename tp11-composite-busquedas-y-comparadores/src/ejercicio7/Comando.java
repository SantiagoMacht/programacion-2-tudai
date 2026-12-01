package ejercicio7;

import java.util.ArrayList;

import ejercicio7.Condiciones.Condicion;

public class Comando extends ElementoTarjeta {
	private String instruccion;
	private double gastoBateria;
	private int tiempoEjecucion;
	
	public Comando (String instruccion, double gastoMah, int tiempo) {
		this.instruccion = instruccion;
		this.gastoBateria = gastoMah;
		this.tiempoEjecucion = tiempo;
	}
	
	@Override
	public int getCantTarjetas() {
		return 1;
	}

	@Override
	public ElementoTarjeta getCopiaRestringida(Condicion cc) {
		if(cc.cumple(this)){
			return new Comando(this.getInstruccion(), this.getGastoBateria(), this.getTiempoEjecucion());
		}
		return null;
	}
	
	@Override
	public ArrayList<String> getInstrucciones() {
		ArrayList<String> resultado = new ArrayList<>();
		resultado.add(getInstruccion());
		return resultado;
	}

	public String getInstruccion() {
		return instruccion;
	}

	public void setInstruccion(String instruccion) {
		this.instruccion = instruccion;
	}

	public double getGastoBateria() {
		return gastoBateria;
	}

	public void setGastoMah(double gastoMah) {
		this.gastoBateria = gastoMah;
	}

	public int getTiempoEjecucion() {
		return tiempoEjecucion;
	}

	public void setTiempoEjecucion(int tiempoEjecucion) {
		this.tiempoEjecucion = tiempoEjecucion;
	}

	
}
