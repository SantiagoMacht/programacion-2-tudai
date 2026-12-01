package ejercicio1;

import java.util.ArrayList;

public class EmpresaAgricola {
	private ArrayList<ProductoQuimico> productos;
	
	public ArrayList<ProductoQuimico> productosQueTratan (Enfermedad enf){
		ArrayList<ProductoQuimico> resultado = new ArrayList<>();
		for(int i = 0; i < productos.size(); i++) {
			ProductoQuimico prod = productos.get(i);
			if (enf.meSirve(prod)) {
				resultado.add(prod);
			}
		}
		return resultado;
	}
	
	public ArrayList<ProductoQuimico> productosQueTratan (Enfermedad enf, Cultivo cul){
		ArrayList<ProductoQuimico> resultado = new ArrayList<>();
		for(int i = 0; i < productos.size(); i++) {
			ProductoQuimico prod = productos.get(i);
			if(enf.meSirve(prod) && !prod.seDesaconseja(cul)) {
				resultado.add(prod);
			}
		}
		return resultado;
	}
	
	
}
