package ejercicio2;

import java.util.ArrayList;

public class Ninio {
	private int dni;
	private ArrayList<String> regalos;
	
	public Ninio (int dni) {
		this.dni = dni;
		this.regalos = new ArrayList<>();
	}

	public int getDni() {
		return dni;
	}
	
	public ArrayList<String> getRegalos(){
		return new ArrayList<>(regalos);
	}
	
	public void addRegalo(String r) {
		regalos.add(r);
	}
	
	public void removeRegalos() {
		
	}

	@Override
	public boolean equals(Object obj) {
		try {
			Ninio that = (Ninio) obj;
			return dni==(that.getDni());
		}catch(Exception e) {
			return false;
		}
	}

	
	
}
