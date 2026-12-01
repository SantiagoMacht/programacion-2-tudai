package ejercicio2;

public class AlarmaLuminosa extends Alarma {
	private Luz luces;
	
	public AlarmaLuminosa(Timbre timbres, Luz luces) {
		super(timbres);
		this.luces = luces;
	}
	
	public void comprobar() {
		super.comprobar();
		if (super.hayConflicto()) {
			luces.encender();
		}
	}
}
