package Series;

public class Serie {
	String titulo;
	String descripcion;
	String creador;
	String genero;
	Temporada[] temporadas;
	
	public Serie (String titulo, String descripcion, String creador, String genero, int cantTemporadas) {
		this.titulo = titulo;
		this.descripcion = descripcion;
		this.creador = creador;
		this.genero = genero;
		temporadas = new Temporada [cantTemporadas];
	}
	
	public int getEpisodiosVistosXSerie() {
		int totalVistos = 0;
		for(int i = 0; i < temporadas.length; i++) {
			totalVistos += temporadas[i].getEpisodiosVistos();
		}
		return totalVistos;
	}
	
	public int getEpisodiosTotalesXSerie() {
		int totalidadEpisodios = 0;
		for(int i = 0; i < temporadas.length; i++) {
			totalidadEpisodios += temporadas[i].getEpisodiosTotales();
		}
		return totalidadEpisodios;
	}
	
	public int getEpisodiosCalificacionXSerie() {
		int totalPuntaje = 0;
		for(int i = 0; i < temporadas.length; i++) {
			totalPuntaje += temporadas[i].getEpisodiosCalificacion();
		}
		return totalPuntaje;
	}
	
	public int getEpisodiosCalificadosXSerie() {
		int totalCalificados = 0;
		for(int i = 0; i < temporadas.length; i++) {
			totalCalificados += temporadas[i].getEpisodiosCalificados();
		}
		return totalCalificados;
	}
	
	public double getPromedioEpisodiosCalificadosXSerie() {
		int episodiosCalificados = getEpisodiosCalificadosXSerie();
		int episodiosCalificacion = getEpisodiosCalificacionXSerie();
		
		return (episodiosCalificacion/episodiosCalificados);
	}
	
	public boolean seVioTodosEpisodios() {
		int totalEpisodiosVistos;
		int totalEpisodios;
		
		totalEpisodiosVistos = getEpisodiosVistosXSerie();
		totalEpisodios = getEpisodiosTotalesXSerie();
		
		return (totalEpisodiosVistos == totalEpisodios);
		
	}
}
