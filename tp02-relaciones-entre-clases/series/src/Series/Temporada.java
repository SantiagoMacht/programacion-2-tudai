package Series;

public class Temporada {
	Episodio[] episodios;
	
	public Temporada (int cantidadEpisodios) {
		episodios = new Episodio[cantidadEpisodios];
	}
	
	public int getEpisodiosVistos() {
		int totalVistos = 0;
		for (int i = 0; i < episodios.length; i++) {
			if (episodios[i].getVisto()) {
				totalVistos++;
			}
		}
		return totalVistos;
	}
	
	public int getEpisodiosTotales() {
		int totalEpisodios = 0;
		for (int i = 0; i < episodios.length; i++) {
			totalEpisodios++;
		}
		return totalEpisodios;
	}
	
	public int getEpisodiosCalificacion() {
		int totalPuntaje = 0;
		for (int i = 0; i < episodios.length; i++) {
			if (episodios[i].getVisto()) {
				totalPuntaje += episodios[i].getcalificacion();
			}
		}
		return totalPuntaje;
	}
	
	public int getEpisodiosCalificados() {
		int totalEpisodiosCalificados = 0;
		for (int i = 0; i < episodios.length; i++) {
			if (episodios[i].getVisto()) {
				totalEpisodiosCalificados++;
			}
		}
		return totalEpisodiosCalificados;
	}
	
	public double getPromedioEpisodiosCalificados() {
		int episodiosCalificados = getEpisodiosCalificados();
		int episodiosCalificacion = getEpisodiosCalificacion();
		
		return (episodiosCalificacion/episodiosCalificados);
	}
}
