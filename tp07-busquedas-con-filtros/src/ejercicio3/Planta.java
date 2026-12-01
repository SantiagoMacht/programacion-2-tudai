package ejercicio3;
import java.util.ArrayList;

public class Planta {
	private String nombreCientifico;
	private ArrayList<String> nombresVulgares;
	private String clasificacion;
	private String familia;
	private String clase;
	private String plantaDe;
	private int riego;
	private int sol;
	
	public Planta(String nombreCientifico, String clasificacion, String familia,
			String clase, String plantaDe, int riego, int sol) {
		this.nombreCientifico = nombreCientifico;
		this.nombresVulgares = new ArrayList<>();
		this.clasificacion = clasificacion;
		this.familia = familia;
		this.clase = clase;
		this.plantaDe = "plata de "+plantaDe;
		this.riego = riego;
		this.sol = sol;
	}
	
	public void addNombreVulgar(String nv) {
		if(!nombresVulgares.contains(nv)) {
			nombresVulgares.add(nv);
		}
	}
	
	public boolean tieneNombreCientificoContienePalabra(String p) {
		return nombreCientifico.equalsIgnoreCase(p);
	}
	
	public boolean tieneNombreVulgar(String n) {
		return nombresVulgares.contains(n);
	}
	
	public boolean tieneClasificacion (String c) {
		return clasificacion.equalsIgnoreCase(c);
	}
	
	public boolean esNivelSolSuperior(int n) {
		return sol > n;
	}
	
	public boolean esNivelRiegoSuperior(int n) {
		return riego > n;
	}
	
	public boolean deAmbiente(String a) {
		return plantaDe.toUpperCase().contains(a.toUpperCase());
	}
	
}
