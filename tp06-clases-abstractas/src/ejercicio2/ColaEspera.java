package ejercicio2;

import java.util.ArrayList;

public class ColaEspera {
	ArrayList<Elemento> elementos;
	
	public ColaEspera() {
		this.elementos = new ArrayList<>();
	}
	
	public void addElemento(Elemento nuevoElem) {
		boolean insertado = false;
		for(int i = 0; i < elementos.size(); i++) {
			if(nuevoElem.esMayor(elementos.get(i))) {
				elementos.add(i, nuevoElem);
				insertado = true;
			}
		}
		
		if (!insertado) {
			elementos.add(nuevoElem);
		}
	}
}
