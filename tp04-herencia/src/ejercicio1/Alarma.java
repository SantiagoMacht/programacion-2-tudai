package ejercicio1;

public class Alarma {
	protected boolean vidrioRoto;
	protected boolean puertaVentanaAbierta;
	protected boolean movimiento;
	Timbre timbres;
	
	public Alarma(Timbre timbres) {
		this.vidrioRoto = false;
		this.puertaVentanaAbierta = false;
		this.movimiento = false;
		this.timbres = timbres;
	}
	
	public void comprobar() {
		if(vidrioRoto || puertaVentanaAbierta || movimiento) {
			timbres.hacerSonar();
		}else {
			System.out.println("no hay peligro");
		}
	}

	public boolean isVidrioRoto() {
		return vidrioRoto;
	}

	public void setVidrioRoto(boolean vidrioRoto) {
		this.vidrioRoto = vidrioRoto;
	}

	public boolean isPuertaVentanaAbierta() {
		return puertaVentanaAbierta;
	}

	public void setPuertaVentanaAbierta(boolean puertaVentanaAbierta) {
		this.puertaVentanaAbierta = puertaVentanaAbierta;
	}

	public boolean isMovimiento() {
		return movimiento;
	}

	public void setMovimiento(boolean movimiento) {
		this.movimiento = movimiento;
	}
}
