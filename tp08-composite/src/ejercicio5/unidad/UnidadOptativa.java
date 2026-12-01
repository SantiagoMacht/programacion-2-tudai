package ejercicio5;

public class UnidadOptativa extends Unidad {
	 
	@Override
	public int getPuntaje() {
		int puntaje = 0;
		int puntajeMayor = 0;
		for(int i = 0; i < elementos.size(); i++) {
			puntaje = elementos.get(i).getPuntaje();
			if(puntaje > puntajeMayor) {
				puntajeMayor = puntaje;
			}
		}
		return puntajeMayor;
	}

	@Override
	public int getTiempoEstimado() {
		int tiempo = 0;
		int tiempoMayor = 0;
		for(int i = 0; i < elementos.size(); i++) {
			tiempo = elementos.get(i).getTiempoEstimado();
			if(tiempo > tiempoMayor) {
				tiempoMayor = tiempo;
			}
		}
		return tiempoMayor;
	}

}
