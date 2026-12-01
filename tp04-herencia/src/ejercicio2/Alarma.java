package ejercicio2;
import java.util.ArrayList;

public class Alarma {
	protected Timbre timbres;
	protected ArrayList<Sensor> sensores;
	
	public Alarma(Timbre timbres) {
		this.timbres = timbres;
		this.sensores = new ArrayList<>();
	}
	
	public void comprobar() {
		ArrayList<String> zonasEnConflicto = new ArrayList<>();
		for(int i = 0; i < sensores.size(); i++) {
			if(sensores.get(i).isActivado()) {
				zonasEnConflicto.add(sensores.get(i).getZona());
			}
		}
		
		if(!zonasEnConflicto.isEmpty()) {
			timbres.hacerSonar();
			System.out.println("zonas en conflicto: ");
			for(int i = 0; i < zonasEnConflicto.size(); i++) {
				System.out.println(zonasEnConflicto.get(i));
			}
		}else {
			System.out.println("no hay peligro");
		}
	}
	
	public boolean hayConflicto() {
		for(int i = 0; i < sensores.size(); i++) {
			if(sensores.get(i).isActivado()) {
				return true;
			}
		}
		return false;
	}
	
	public void addSensor(Sensor sensor) {
		sensores.add(sensor);
	}

}
