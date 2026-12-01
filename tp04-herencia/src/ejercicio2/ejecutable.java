
package ejercicio2;

public class ejecutable {

	public static void main(String[] args) {
		Timbre timbre = new Timbre();
		Luz luz = new Luz();
		
		AlarmaLuminosa alarma = new AlarmaLuminosa(timbre, luz);
		Sensor ventana = new Sensor("ventana");
		Sensor puerta = new Sensor("puerta");
		Sensor movimiento = new Sensor ("movimiento");
		
		alarma.addSensor(ventana);
		alarma.addSensor(puerta);
		alarma.addSensor(movimiento);
		
		ventana.setActivado(false);
		alarma.comprobar();
	}

}
