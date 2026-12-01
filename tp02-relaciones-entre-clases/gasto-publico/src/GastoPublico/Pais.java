package GastoPublico;

public class Pais {
	Provincia[] provincias;
	
	public Pais(Provincia[] provincias) {
		this.provincias = new Provincia [provincias.length];
	}
	
	public String getProvsEnDeficit () {
		String provsEnDeficit = "";
		for(int i = 0; i < provincias.length; i++) {
			int ciudadesDeficit = provincias[i].getCantidadCiudadesDeficit();
			double mitadCiudades = (provincias[i].getCiudadesTotal())/2;
			if(ciudadesDeficit > mitadCiudades) {
				provsEnDeficit += provincias[i].getNombreProvincia();
				provsEnDeficit += ", ";
			}
		}
		return provsEnDeficit;
	}
	
	public String getCiudadesEnDeficitTotal() {
		String ciudadesEnDeficit = "";
		for(int i = 0; i < provincias.length; i++) {
			ciudadesEnDeficit += provincias[i].getCiudadesDeficit();
			ciudadesEnDeficit += ", ";
		}
		return ciudadesEnDeficit;
	}
}

