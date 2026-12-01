package ejercicio1;

public class AlarmaLuminosa extends Alarma {
	private Luz luces;
	
	public AlarmaLuminosa(Timbre timbres, Luz luces) {
		super(timbres);
		this.luces = luces;
	}
	
	public void comprobar() {
		if(vidrioRoto || puertaVentanaAbierta || movimiento) {
			timbres.hacerSonar();
			luces.encender();
		}else {
			System.out.println("no hay peligro");
		}
	}
}
