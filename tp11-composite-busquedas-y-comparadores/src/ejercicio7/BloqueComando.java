package ejercicio7;

import java.util.ArrayList;

import ejercicio7.Condiciones.Condicion;

public class BloqueComando extends ElementoTarjeta{
	private static int extraMah = 5;
	private ArrayList<ElementoTarjeta> elementos;
	
	public BloqueComando() {
		this.elementos = new ArrayList<>();
	}
	@Override
	public double getGastoBateria() {
		double gastoBateria = 0;
		int tiempo = 0;
		for(int i = 0; i < elementos.size(); i++) {
			gastoBateria += elementos.get(i).getGastoBateria();
			tiempo += elementos.get(i).getTiempoEjecucion();
		}
		return gastoBateria + extraMah*tiempo;
	}
	@Override
	public int getTiempoEjecucion() {
		int total = 0;
		for(int i = 0; i < elementos.size(); i++) {
			total += elementos.get(i).getTiempoEjecucion();
		}
		return total;
	}
	@Override
	public int getCantTarjetas() {
		int total = 0;
		for(int i = 0; i < elementos.size(); i++) {
			total += elementos.get(i).getCantTarjetas();
		}
		return total + 1;
	}
	@Override
	public ElementoTarjeta getCopiaRestringida(Condicion cc) {
		BloqueComando bloque = crearBloque();
		boolean agrego = false;
		for(int i = 0; i < elementos.size(); i++) {
			if(cc.cumple(elementos.get(i))) {
				bloque.addElemento(elementos.get(i));
				agrego = true;
			}
		}
		if(agrego) {
			return bloque;
		}
		return null;
		
	}
	
	private BloqueComando crearBloque() {
		return new BloqueComando();
	}
	
	public void addElemento(ElementoTarjeta ee) {
		elementos.add(ee);
	}
	@Override
	public ArrayList<String> getInstrucciones() {
		ArrayList<String> resultado = new ArrayList<>();
		for(int i = 0; i < elementos.size(); i++) {
			resultado.add(elementos.get(i).getInstrucciones()+",");
		}
		return resultado;
	}
}
