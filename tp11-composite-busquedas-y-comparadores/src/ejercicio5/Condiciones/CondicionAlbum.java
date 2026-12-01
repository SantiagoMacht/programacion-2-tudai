package ejercicio5.Condiciones;

import ejercicio5.Figurita;

public class CondicionAlbum extends Condicion {
	private String album;
	
	public CondicionAlbum(String album) {
		this.album = album;
	}
	@Override
	public boolean cumple(Figurita ff) {
		return ff.getAlbum().equals(album);
	}

}
