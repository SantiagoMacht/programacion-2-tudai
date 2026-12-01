package ejercicio4;

public class Cualidad {
	private boolean cualidad1;
	private boolean cualidad2;
	private boolean cualidad3;
	private boolean cualidadPuraSangre;
	
	
	public Cualidad (boolean cualidad1, boolean cualidad2, boolean cualidad3, boolean cualidadPuraSangre) {
		this.cualidad1 = cualidad1;
		this.cualidad2 = cualidad2;
		this.cualidad3 = cualidad3;
		this.cualidadPuraSangre = cualidadPuraSangre;
	}

	public boolean isCualidad1() {
		return cualidad1;
	}

	public void setCualidad1(boolean cualidad1) {
		this.cualidad1 = cualidad1;
	}

	public boolean isCualidad2() {
		return cualidad2;
	}

	public void setCualidad2(boolean cualidad2) {
		this.cualidad2 = cualidad2;
	}

	public boolean isCualidadPuraSangre() {
		return cualidadPuraSangre;
	}

	public void setCualidadPuraSangre(boolean cualidadPuraSangre) {
		this.cualidadPuraSangre = cualidadPuraSangre;
	}

	public boolean isCualidad3() {
		return cualidad3;
	}

	public void setCualidad3(boolean cualidad3) {
		this.cualidad3 = cualidad3;
	}
	
	
	
}
