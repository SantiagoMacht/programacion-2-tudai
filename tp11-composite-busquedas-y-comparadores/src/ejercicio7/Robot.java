package ejercicio7;

import java.util.ArrayList;

public class Robot {
	private String nombre;
	private double bateriaRobot;
	private ArrayList<ElementoTarjeta> programa;
	
	public Robot(String nombre, double bateriaRobot) {
		this.nombre = nombre;
		this.bateriaRobot = bateriaRobot;
		this.programa = new ArrayList<>();
	}
	
	public void ejecutarPorgrama() {
		String ejecucion = ejecutar();
		if(ejecucion != null) {
			double gastoBateria = 0;
			for(int i = 0; i < programa.size(); i++) {
				gastoBateria += programa.get(i).getGastoBateria();
			}
			this.setBateriaRobot(bateriaRobot - gastoBateria);
		}
	}
	
	public String ejecutar(){
		String resultado = "";
		if(this.sePuedeEjecutar()) {
			for(int i = 0; i < programa.size(); i++) {
				ElementoTarjeta ee = programa.get(i);
				for(int j = 0; j < ee.getInstrucciones().size(); j++) {
					resultado += ee.getInstrucciones().get(i);
				}
			}
			return resultado;
		}
		return null;
	}
	
	public boolean sePuedeEjecutar() {
		double gastoBateria = 0;
		for(int i = 0; i < programa.size(); i++) {
			gastoBateria += programa.get(i).getGastoBateria();
		}
		return gastoBateria < getBateriaRobot();
	}
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getBateriaRobot() {
		return bateriaRobot;
	}

	public void setBateriaRobot(double bateriaRobot) {
		this.bateriaRobot = bateriaRobot;
	}

	public void addElemento(ElementoTarjeta ee) {
		programa.add(ee);
	}
	
	
}
