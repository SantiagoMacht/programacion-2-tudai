package GastoPublico;

public class Provincia {
	Ciudad[] ciudades;
	String nombre;
	
	public Provincia (Ciudad[] ciudades, String nombre) {
		this.ciudades = new Ciudad[ciudades.length];
		this.nombre = nombre;
	}
	
	public String getCiudadesDeficit() {
		String ciudadesDeficit = "";
		for(int i = 0; i < ciudades.length; i++) {
			if(ciudades[i].tieneDeficit()) {
				ciudadesDeficit += ciudades[i].getNombreCiudad();
				ciudadesDeficit += ", ";
			}
		}
		return ciudadesDeficit;
	}
	
	public int getCantidadCiudadesDeficit() {
		int ciudadesDeficit = 0;
		for(int i = 0; i < ciudades.length; i++) {
			if(ciudades[i].tieneDeficit()) {
				ciudadesDeficit++;
			}
		}
		return ciudadesDeficit;
	}
	
	public int getCiudadesTotal() {//tengo que tener en cuenta que la ciudad tenga 100mil habitantes?
		int ciudadesTotales = 0;
		for(int i = 0; i < ciudades.length; i++) {
			ciudadesTotales++;
		}
		return ciudadesTotales;
	}
	
	public String getNombreProvincia() {
		return nombre;
	}
	
	
}


