package ejercicio2;

import java.util.ArrayList;

public class Carta extends ElementoNavidad{
	private Ninio ninio;
	
	public Carta (Ninio n) {
		this.ninio = n;
	}
	
	@Override
	public ArrayList<String> getRegalos() {
		ArrayList<String> retorno = new ArrayList<>();
		retorno.addAll(ninio.getRegalos());
		return retorno;
	}

	@Override
	public int cantCartas() {
		return 1;
	}
	
	public Ninio getNinio() {
		return ninio;
	}
	
	

}
