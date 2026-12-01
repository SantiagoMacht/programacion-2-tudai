
package ejercicio1;

public class ejecutable {

	public static void main(String[] args) {
		Timbre timbre = new Timbre();
		Luz luz = new Luz();
		
		AlarmaLuminosa alarma = new AlarmaLuminosa(timbre, luz);
		alarma.setMovimiento(true);
		alarma.comprobar();

	}

}
