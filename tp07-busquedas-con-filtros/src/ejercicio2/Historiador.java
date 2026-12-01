package ejercicio2;
import java.util.ArrayList;
import ejercicio2.filtros.Filtro;

public class Historiador {
	private ArrayList<Documento> documentos;
	
	public Historiador (String nombre) {
		this.documentos = new ArrayList<>();
	}
	
	public ArrayList<Documento> getDocumentos() {
        return new ArrayList<>(documentos);
    }
	
	public ArrayList<Documento> buscarDocumento(Filtro f){
		ArrayList<Documento> resultado = new ArrayList<Documento>();
		for(int i = 0; i < documentos.size(); i++) {
			Documento d = documentos.get(i);
			if(f.cumple(d)) {
				resultado.add(d);
			}
		}
		return resultado;
	}
}
