package ejercicio2;
import java.util.ArrayList;

public class Buzon extends ElementoNavidad {
	private String nombre;
	private ArrayList<ElementoNavidad> elementos;
	private ArrayList<Ninio> niniosBuenos;
	
	public Buzon(String nombre) {
		this.nombre = nombre;
		this.elementos = new ArrayList<>();
	}
	
	public ArrayList<Ninio> getNinios(){
		return new ArrayList<>(niniosBuenos);
	}
	
	public void addNinio(Ninio n) {
		niniosBuenos.add(n);
	}
	
	public void depositarCarta(Carta c) {
		if(niniosBuenos.contains(c.getNinio())) {
			this.elementos.add(c);
		}
	}
	
	public void addElemento(ElementoNavidad e) {
		elementos.add(e);
	}
	
	@Override
	public ArrayList<String> getRegalos() {
		ArrayList<String> retorno = new ArrayList<>();
		for(int i = 0; i < elementos.size(); i++) {
			retorno.addAll(elementos.get(i).getRegalos());
		}
		return retorno;
	}

	@Override
	public int cantCartas() {
		int total = 0;
		for(int i = 0; i < elementos.size(); i++) {
			total += elementos.get(i).cantCartas();
		}
		return total;
	}

}
